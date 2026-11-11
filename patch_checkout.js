const fs = require('fs');
const filePath = 'bmc/frontend/src/pages/CheckoutPage.tsx';
let content = fs.readFileSync(filePath, 'utf8');

// 1. Add isSubmittingRef near calculationRequestIdRef
if (!content.includes('const isSubmittingOrderRef = useRef<boolean>(false);')) {
    const target = 'const calculationRequestIdRef = useRef<number>(0);';
    if (!content.includes(target)) {
        console.error('Target calculationRequestIdRef not found');
        process.exit(1);
    }
    content = content.replace(target, `${target}\n    const isSubmittingOrderRef = useRef<boolean>(false);`);
}

// 2. Guard the empty cart useEffect
const oldEffect = `    useEffect(() => {
        if (!hasCheckedCart) return;

        if (cartItems.length === 0) {
            // Cart is truly empty (not just hydrating) — clear the flag and go back to store
            sessionStorage.removeItem('checkout_active');
            navigate('/store');
        }
    }, [hasCheckedCart, cartItems.length, navigate]);`;

const newEffect = `    useEffect(() => {
        if (!hasCheckedCart || isSubmittingOrderRef.current) return;

        if (cartItems.length === 0) {
            // Cart is truly empty (not just hydrating) — clear the flag and go back to store
            sessionStorage.removeItem('checkout_active');
            navigate('/store');
        }
    }, [hasCheckedCart, cartItems.length, navigate]);`;

if (content.includes(oldEffect)) {
    content = content.replace(oldEffect, newEffect);
} else {
    console.error('oldEffect not found');
    process.exit(1);
}

// 3. Set isSubmittingOrderRef.current = true in handlePlaceOrder
const oldHandle = `    const handlePlaceOrder = async () => {
        setProcessing(true);
        setOrderMessage('');`;

const newHandle = `    const handlePlaceOrder = async () => {
        isSubmittingOrderRef.current = true;
        setProcessing(true);
        setOrderMessage('');`;

if (content.includes(oldHandle)) {
    content = content.replace(oldHandle, newHandle);
} else {
    console.error('oldHandle not found');
    process.exit(1);
}

// 4. On catch in handlePlaceOrder, reset isSubmittingOrderRef.current = false
const oldCatch = `        } catch (error: any) {
            console.error('Order error:', error);`;

const newCatch = `        } catch (error: any) {
            isSubmittingOrderRef.current = false;
            console.error('Order error:', error);`;

if (content.includes(oldCatch)) {
    content = content.replace(oldCatch, newCatch);
} else {
    console.error('oldCatch not found');
    process.exit(1);
}

// 5. On failed payU error reset isSubmittingOrderRef
const oldPayUError = `                        } catch (payUError: any) {
                            console.error("PayU payment failed:", payUError);`;
const newPayUError = `                        } catch (payUError: any) {
                            isSubmittingOrderRef.current = false;
                            console.error("PayU payment failed:", payUError);`;
if (content.includes(oldPayUError)) {
    content = content.replace(oldPayUError, newPayUError);
}

fs.writeFileSync(filePath, content, 'utf8');
console.log('Successfully updated CheckoutPage.tsx!');

