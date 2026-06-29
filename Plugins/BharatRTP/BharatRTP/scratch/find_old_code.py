import json

log_path = r"C:\Users\Ayush\.gemini\antigravity\brain\b673e218-6380-4fde-b7d5-fcb57009f4b1\.system_generated\logs\transcript.jsonl"
out_path = r"C:\Users\Ayush\Music\Mods\antigravpl\BharatRTP\old_location_util.json"

with open(log_path, 'r', encoding='utf-8') as f:
    for line in f:
        if not line.strip():
            continue
        try:
            data = json.loads(line)
            # Find the first model response containing a file write or view of LocationUtil.java before we rewrote it.
            # We want the original code of LocationUtil.java.
            # We can search in tool_calls or response text.
            if "tool_calls" in data and data["tool_calls"]:
                for tc in data["tool_calls"]:
                    if tc.get("name") == "default_api:write_to_file" or tc.get("name") == "write_to_file":
                        args = tc.get("args", {})
                        if "LocationUtil.java" in args.get("TargetFile", ""):
                            # Let's write the arguments of this tool call.
                            with open(out_path, 'w', encoding='utf-8') as out_f:
                                json.dump(args, out_f, indent=2)
                            print("Found and extracted old LocationUtil write_to_file call!")
                            exit(0)
        except Exception as e:
            pass

print("Not found.")
