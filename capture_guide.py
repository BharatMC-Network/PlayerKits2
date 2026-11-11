import os, time
from playwright.sync_api import sync_playwright

OUT_DIR = r"C:\Users\brdsh\.gemini\antigravity\brain\00f79c70-c13f-4e0c-8b06-4226d4b5dd70\guide_assets"
os.makedirs(OUT_DIR, exist_ok=True)

with sync_playwright() as p:
    browser = p.chromium.launch(headless=True)

    # 1. Dukaandar phone simulation (mobile)
    dukaandar_ctx = browser.new_context(
        viewport={"width": 412, "height": 915},
        user_agent="Mozilla/5.0 (Linux; Android 13; SM-G981B) AppleWebKit/537.36 Chrome/116.0 Mobile Safari/537.36"
    )
    d_page = dukaandar_ctx.new_page()

    print("Step 1: Topup page...")
    d_page.goto("https://bharatmc.net/topup", wait_until="networkidle")
    time.sleep(2)
    d_page.screenshot(path=os.path.join(OUT_DIR, "step1_dukaandar_phone.png"))

    # 2. Select amount (e.g. ₹100 or ₹250)
    print("Step 2: Topup amount select...")
    # Scroll slightly to show pack selection
    d_page.evaluate("window.scrollBy(0, 250)")
    time.sleep(1)
    d_page.screenshot(path=os.path.join(OUT_DIR, "step2_dukaandar_amount.png"))

    # 3. User phone context: Login as ZodiPlayz
    user_ctx = browser.new_context(
        viewport={"width": 412, "height": 915},
        user_agent="Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 Chrome/116.0 Mobile Safari/537.36"
    )
    u_page = user_ctx.new_page()

    print("Step 4: Login page...")
    u_page.goto("https://bharatmc.net/login", wait_until="networkidle")
    time.sleep(1.5)

    try:
        inputs = u_page.query_selector_all("input")
        if len(inputs) >= 2:
            inputs[0].fill("ZodiPlayz")
            inputs[1].fill("Shado123")
            time.sleep(0.5)
            u_page.screenshot(path=os.path.join(OUT_DIR, "step4_user_login.png"))
            btn = u_page.query_selector('button[type="submit"]') or u_page.query_selector('button:has-text("Log In")')
            if btn:
                btn.click()
                time.sleep(3)
    except Exception as e:
        print("Login err:", e)

    print("Step 5: Store catalog...")
    u_page.goto("https://bharatmc.net/store", wait_until="networkidle")
    time.sleep(2)
    u_page.screenshot(path=os.path.join(OUT_DIR, "step5_user_store.png"))

    # Add an item to cart
    print("Step 6: Add to Cart...")
    add_btns = u_page.query_selector_all('button:has-text("Add to Cart")')
    if add_btns:
        add_btns[0].click()
        time.sleep(1.5)
    u_page.screenshot(path=os.path.join(OUT_DIR, "step6_user_cart.png"))

    print("Step 7: Checkout page...")
    u_page.goto("https://bharatmc.net/checkout", wait_until="networkidle")
    time.sleep(3)
    # Scroll down to reveal BMC Wallet & Redeem Voucher input
    u_page.evaluate("window.scrollBy(0, 380)")
    time.sleep(1)
    u_page.screenshot(path=os.path.join(OUT_DIR, "step7_user_checkout.png"))

    browser.close()
    print("Capture completed successfully!")
