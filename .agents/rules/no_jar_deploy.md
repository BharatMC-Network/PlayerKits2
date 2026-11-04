# JAR Deployment Rule

CRITICAL RESTRICTION:
- NEVER upload, scp, sftp, copy, or deploy compiled plugin JAR files (or mod JARs) to any VPS, remote server, or production container.
- NEVER git clone, compile, or build plugin/mod JARs on the remote VPS or production servers. All compilation must happen locally or in CI pipelines.
- NEVER tell the user to fetch or copy JAR files from a remote VPS directory. Build deliverables must ALWAYS and ONLY be placed locally in `build_artifacts\`.
- Deployment and uploading of JARs to servers/VPS is STRICTLY the user's responsibility.
- Only compile and save build artifacts locally in `D:\BharatMC\BharatMC V5.0\build_artifacts\`.
- Never touch remote proxy or server plugin directories.

