import os
from PIL import Image, ImageDraw, ImageFont

DIR = r"C:\Users\brdsh\.gemini\antigravity\brain\00f79c70-c13f-4e0c-8b06-4226d4b5dd70\guide_assets"

def draw_highlight_box(img_path, out_path, box, text, color="#FF0055", bg_banner=None):
    im = Image.open(img_path).convert("RGBA")
    overlay = Image.new("RGBA", im.size, (0, 0, 0, 0))
    draw = ImageDraw.Draw(overlay)
    
    # Draw glowing rounded rectangle / circle
    x0, y0, x1, y1 = box
    draw.rectangle([x0, y0, x1, y1], outline=color, width=4)
    
    # Draw badge with step number/label
    badge_w = len(text) * 8 + 24
    badge_h = 28
    draw.rectangle([x0, max(0, y0 - badge_h), x0 + badge_w, y0], fill=color)
    
    # Try default font
    try:
        font = ImageFont.truetype("arial.ttf", 14)
    except:
        font = ImageFont.load_default()
        
    draw.text((x0 + 8, max(4, y0 - badge_h + 5)), text, fill="white", font=font)
    
    combined = Image.alpha_composite(im, overlay)
    combined.convert("RGB").save(out_path, "PNG")
    print(f"Annotated: {out_path}")

# Step 1: Dukaandar phone opening topup URL
draw_highlight_box(
    os.path.join(DIR, "step1_dukaandar_phone.png"),
    os.path.join(DIR, "annotated_step1.png"),
    [20, 10, 392, 110],
    "1. Dukaandar phone me topup link"
)

# Step 2: Dukaandar selecting amount & clicking Recharge
draw_highlight_box(
    os.path.join(DIR, "step2_dukaandar_amount.png"),
    os.path.join(DIR, "annotated_step2.png"),
    [24, 280, 388, 480],
    "2. Amount select & One-Click Pay"
)

# Step 4: Login with ZodiPlayz
draw_highlight_box(
    os.path.join(DIR, "step4_user_login.png"),
    os.path.join(DIR, "annotated_step4.png"),
    [30, 260, 382, 490],
    "4. ZodiPlayz ID se Log In karein"
)

# Step 5: Store item selection
draw_highlight_box(
    os.path.join(DIR, "step5_user_store.png"),
    os.path.join(DIR, "annotated_step5.png"),
    [20, 200, 392, 450],
    "5. Rank / Product Select karein"
)

# Step 7: Checkout page - Paste Redeem Code & Pay with Wallet
draw_highlight_box(
    os.path.join(DIR, "step7_user_checkout.png"),
    os.path.join(DIR, "annotated_step7.png"),
    [16, 260, 396, 420],
    "7. Redeem 16-Digit Code & Pay"
)

# Create a voucher receipt mockup illustration (Step 3)
receipt = Image.new("RGB", (412, 500), color="#0F172A")
draw = ImageDraw.Draw(receipt)
draw.rectangle([20, 30, 392, 470], outline="#10B981", width=3, fill="#1E293B")
try:
    f_title = ImageFont.truetype("arial.ttf", 20)
    f_code = ImageFont.truetype("cour.ttf", 22)
    f_sub = ImageFont.truetype("arial.ttf", 13)
except:
    f_title = f_code = f_sub = ImageFont.load_default()

draw.text((80, 60), "Payment Successful!", fill="#34D399", font=f_title)
draw.text((45, 110), "Dukaandar ke phone screen par ye code aayega:", fill="#94A3B8", font=f_sub)

# Code box
draw.rectangle([40, 160, 372, 230], outline="#F59E0B", width=2, fill="#0F172A")
draw.text((65, 182), "BMC-9824-7105-3391", fill="#FBBF24", font=f_code)

draw.text((45, 260), "Is 16-digit code ka photo le lein ya WhatsApp", fill="#CBD5E1", font=f_sub)
draw.text((45, 285), "par mangwa lein. Ab dukaandar ka kaam khatam!", fill="#CBD5E1", font=f_sub)

# Draw circle around the code
draw.rectangle([35, 155, 377, 235], outline="#EF4444", width=3)
draw.text((40, 130), "COPY / SCREENSHOT THIS CODE", fill="#EF4444", font=f_sub)

receipt.save(os.path.join(DIR, "annotated_step3_voucher.png"))
print("All annotations completed!")
