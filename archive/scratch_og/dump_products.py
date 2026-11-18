import subprocess
import json

cmd = [
    'ssh', '-i', 'C:/Users/brdsh/.ssh/id_ed25519', 'root@157.15.98.189',
    'cd /var/www/bharatmc-backend/backend && node -e "const { PrismaClient } = require(\'@prisma/client\'); const p = new PrismaClient(); p.products.findMany({ select: { id: true, name: true, custom_url: true, server: true, image_url: true, second_image: true, show_kit_preview: true, kit_preview_data: true } }).then(x => console.log(JSON.stringify(x)));"'
]
out = subprocess.check_output(cmd)
items = json.loads(out.decode('utf-8'))
for item in items:
    print(f"[{item.get('server')}] {item.get('name')} | slug: {item.get('custom_url')} | img: {item.get('image_url')} | 2nd: {item.get('second_image')} | kit: {item.get('show_kit_preview')} (data: {bool(item.get('kit_preview_data'))})")
