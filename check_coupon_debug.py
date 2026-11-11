import re, json
try:
    import psycopg2
except ImportError:
    import os
    os.system('pip install psycopg2-binary')
    import psycopg2

with open('d:/BharatMC/BharatMC V5.0/bmc/backend/.env') as f:
    text = f.read()

m = re.search(r'DATABASE_URL=["\']?([^"\'\r\n]+)', text)
if m:
    conn = psycopg2.connect(m.group(1))
    cur = conn.cursor()
    cur.execute('SELECT * FROM coupons WHERE code = %s', ('OFF15',))
    colnames = [desc[0] for desc in cur.description]
    row = cur.fetchone()
    print('COUPON:', json.dumps(dict(zip(colnames, [str(x) for x in row])), indent=2))

    cur.execute('SELECT id, username, email, minecraft_username, role FROM users WHERE username ILIKE %s OR minecraft_username ILIKE %s', ('%roizplayz%', '%roizplayz%'))
    user_rows = cur.fetchall()
    user_cols = [desc[0] for desc in cur.description]
    print('USER:', json.dumps([dict(zip(user_cols, [str(x) for x in r])) for r in user_rows], indent=2))

    cur.execute('SELECT id, name, category_id, status FROM products WHERE name ILIKE %s', ('%Celestial%',))
    prod_rows = cur.fetchall()
    prod_cols = [desc[0] for desc in cur.description]
    print('PRODUCT:', json.dumps([dict(zip(prod_cols, [str(x) for x in r])) for r in prod_rows], indent=2))

