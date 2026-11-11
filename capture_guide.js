const { chromium } = require('playwright');
const path = require('path');
const fs = require('fs');

const OUT_DIR = 'C:/Users/brdsh/.gemini/antigravity/brain/00f79c70-c13f-4e0c-8b06-4226d4b5dd70/guide_assets';

async function capture() {
  const browser = await chromium.launch({ headless: true });

  // 1. Dukaandar phone simulation (mobile viewport)
  const dukaandarContext = await browser.newContext({
    viewport: { width: 412, height: 915 },
    userAgent: 'Mozilla/5.0 (Linux; Android 13; SM-G981B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Mobile Safari/537.36'
  });
  const dukaandarPage = await dukaandarContext.newPage();

  console.log('Step 1: Navigating to topup page...');
  await dukaandarPage.goto('https://bharatmc.net/topup', { waitUntil: 'networkidle' });
  await dukaandarPage.waitForTimeout(2000);
  await dukaandarPage.screenshot({ path: path.join(OUT_DIR, 'step1_raw.png') });

  // 2. Select an amount / custom amount
  console.log('Step 2: Topup amount select...');
  await dukaandarPage.screenshot({ path: path.join(OUT_DIR, 'step2_raw.png') });

  // 3. User phone context (Login & Store)
  const userContext = await browser.newContext({
    viewport: { width: 412, height: 915 },
    userAgent: 'Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Mobile Safari/537.36'
  });
  const userPage = await userContext.newPage();

  console.log('Step 3: Login as ZodiPlayz...');
  await userPage.goto('https://bharatmc.net/login', { waitUntil: 'networkidle' });
  await userPage.waitForTimeout(1500);

  // Fill credentials if fields present
  try {
    const userInputs = await userPage.$$('input');
    if (userInputs.length >= 2) {
      await userInputs[0].fill('ZodiPlayz');
      await userInputs[1].fill('Shado123');
      await userPage.waitForTimeout(500);
      await userPage.screenshot({ path: path.join(OUT_DIR, 'step4_login_filled.png') });
      // Find submit button
      const loginBtn = await userPage.$('button[type="submit"]') || await userPage.$('button:has-text("Log In")') || await userPage.$('button:has-text("Login")');
      if (loginBtn) {
        await loginBtn.click();
        await userPage.waitForTimeout(3000);
      }
    }
  } catch (err) {
    console.log('Login attempt note:', err.message);
  }

  console.log('Step 5: Store catalog...');
  await userPage.goto('https://bharatmc.net/store', { waitUntil: 'networkidle' });
  await userPage.waitForTimeout(2000);
  await userPage.screenshot({ path: path.join(OUT_DIR, 'step5_store.png') });

  // Add item to cart
  console.log('Step 6: Add to Cart...');
  const addButtons = await userPage.$$('button:has-text("Add to Cart")');
  if (addButtons.length > 0) {
    await addButtons[0].click();
    await userPage.waitForTimeout(1500);
  }
  await userPage.screenshot({ path: path.join(OUT_DIR, 'step6_cart_added.png') });

  console.log('Step 7: Checkout page with wallet & redeem...');
  await userPage.goto('https://bharatmc.net/checkout', { waitUntil: 'networkidle' });
  await userPage.waitForTimeout(3000);
  await userPage.screenshot({ path: path.join(OUT_DIR, 'step7_checkout.png') });

  // Also take desktop view of checkout for crystal clarity
  const desktopContext = await browser.newContext({ viewport: { width: 1280, height: 900 } });
  const desktopPage = await desktopContext.newPage();
  await desktopPage.goto('https://bharatmc.net/checkout', { waitUntil: 'networkidle' });
  await desktopPage.waitForTimeout(2500);
  await desktopPage.screenshot({ path: path.join(OUT_DIR, 'step7_checkout_desktop.png') });

  await browser.close();
  console.log('All raw screenshots captured!');
}

capture().catch(console.error);
