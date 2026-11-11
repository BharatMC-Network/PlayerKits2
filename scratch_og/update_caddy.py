import subprocess

# Read current Caddyfile
result = subprocess.check_output([
    'ssh', '-i', 'C:/Users/brdsh/.ssh/id_ed25519', 'root@157.15.98.189',
    'cat /etc/caddy/Caddyfile'
])
content = result.decode('utf-8')

# Replace the socialBots UA regex with expanded version
old_regex = r'header_regexp User-Agent (?i)(whatsapp|facebookexternalhit|facebot|discordbot|twitterbot|telegrambot|slackbot|linkedinbot|pinterest)'
new_regex = r'header_regexp User-Agent (?i)(whatsapp|facebookexternalhit|facebot|discordbot|twitterbot|telegrambot|slackbot|linkedinbot|pinterest|iframely|opengraph|metainspector|previewbot|unfurling|embedly|rogerbot|semrushbot|ahrefsbot|prerender|headlesschrome)'

new_content = content.replace(old_regex, new_regex)

# Also add IP range matcher for scanner CIDRs
# Insert after @socialBots block: add remote_ip matcher for 74.220.48.0/24 and 74.220.56.0/24
old_socialbots_block = '''	@socialBots {
		header_regexp User-Agent (?i)(whatsapp|facebookexternalhit|facebot|discordbot|twitterbot|telegrambot|slackbot|linkedinbot|pinterest|iframely|opengraph|metainspector|previewbot|unfurling|embedly|rogerbot|semrushbot|ahrefsbot|prerender|headlesschrome)
	}
	handle @socialBots {'''

new_socialbots_block = '''	@socialBots {
		header_regexp User-Agent (?i)(whatsapp|facebookexternalhit|facebot|discordbot|twitterbot|telegrambot|slackbot|linkedinbot|pinterest|iframely|opengraph|metainspector|previewbot|unfurling|embedly|rogerbot|semrushbot|ahrefsbot|prerender|headlesschrome)
	}
	# Trusted OG preview scanner IP ranges (opengraph.io) - route to backend for dynamic meta
	@ogScannerIPs {
		remote_ip 74.220.48.0/24 74.220.56.0/24
	}
	handle @ogScannerIPs {
		reverse_proxy 127.0.0.1:8888 {
			header_up Host {host}
			header_up X-Real-IP {http.request.header.CF-Connecting-IP}
			header_up X-Forwarded-For {http.request.header.CF-Connecting-IP}
			header_up X-Forwarded-Proto https
			header_up CF-Connecting-IP {http.request.header.CF-Connecting-IP}
			header_up CF-IPCountry {http.request.header.CF-IPCountry}
		}
	}
	handle @socialBots {'''

new_content = new_content.replace(old_socialbots_block, new_socialbots_block)

# Write back
proc = subprocess.run(
    ['ssh', '-i', 'C:/Users/brdsh/.ssh/id_ed25519', 'root@157.15.98.189', 'tee /etc/caddy/Caddyfile'],
    input=new_content.encode('utf-8'),
    capture_output=True
)
if proc.returncode == 0:
    print("Caddyfile updated successfully")
else:
    print("Error:", proc.stderr.decode())
    exit(1)

# Reload Caddy
reload = subprocess.check_output([
    'ssh', '-i', 'C:/Users/brdsh/.ssh/id_ed25519', 'root@157.15.98.189',
    'caddy fmt --overwrite /etc/caddy/Caddyfile && systemctl reload caddy && echo "Caddy reloaded OK"'
])
print(reload.decode())
