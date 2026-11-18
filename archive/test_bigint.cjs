// Helper to safely serialize BigInts to JSON
const jsonStringify = (data) => {
    return JSON.stringify(data, (_, value) => {
        if (typeof value === 'bigint') {
            if (value <= BigInt(Number.MAX_SAFE_INTEGER) && value >= BigInt(Number.MIN_SAFE_INTEGER)) {
                return Number(value);
            }
            return value.toString();
        }
        return value;
    });
};

const testVal = BigInt("9007199254740993"); // Max safe + 2
const data = {
    id: BigInt(123),
    largeId: testVal,
    str: "test",
    arr: [BigInt(1), BigInt(2)]
};

const json = jsonStringify(data);
console.log("Input:", data);
console.log("Output:", json);

const parsed = JSON.parse(json);
if (parsed.largeId === "9007199254740993" && typeof parsed.id === 'number') {
    console.log("✅ BigInt serialization test PASSED");
} else {
    console.log("❌ BigInt serialization test FAILED");
    process.exit(1);
}
