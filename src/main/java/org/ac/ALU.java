package org.ac;

import static org.ac.Register.GP_REGISTER_SIZE;

/**
 * The class the implements the Arithmetic and Login Unit (ALU)
 */
public class ALU {

    /**
     *  Flags register.
     *  Bit 0 (Negative): Set if the result of the last operation executed by the ALU is negative, that is,
     *                    that MSB of the register holding the result is 1.
     *  Bit 1 (Zero): Set if the result of the last operation was exactly zero.
     *  Bit 2 (Carry): Set if a carry occurred in the last operation executed by the ALU.
     *  Bit 3 (Overflow): et if an arithmetic overflow occurred in the last operation executed by the ALU.
     */
    final Register NZCV = new Register(GP_REGISTER_SIZE);

    /**
     * Stores in register out the result of the bitwise inversion of register in (one’s complement).
     * Assume that both registers have the same size.
     */
    public void not(Register out, Register in) {
        // TODO
        for(int i = 0; i < out.getSize(); i++){
            out.setBit(i, !in.getBit(i));
        }

    }

    /**
     * Stores in register out the result of the bitwise logical AND between rin1 and rin2.
     * Assume that all registers have the same size.
     */
    public void and(Register out, Register in1, Register in2) {
        // TODO
        for (int i = 0; i < out.getSize(); i++){
            out.setBit(i, in1.getBit(i) & in2.getBit(i));
        }

        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(false);
        checkFlags4(false, false);
    }

    /**
     * Stores in register out the result of the bitwise logical OR between rin1 and rin2.
     * Assume that all registers have the same size.
     */
    public void or(Register out, Register in1, Register in2) {
        // TODO
        for (int i = 0; i < out.getSize(); i++){
            out.setBit(i, in1.getBit(i) || in2.getBit(i));
        }
        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(false);
        checkFlags4(false, false);
    }

    /**
     * Stores in register out the result of the bitwise logical XOR between rin1 and rin2.
     * Assume that all registers have the same size.
     */
    public void xor(Register out, Register in1, Register in2) {
        // TODO
        for (int i = 0; i < out.getSize(); i++){
            out.setBit(i, in1.getBit(i) != in2.getBit(i));
        }
        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(false);
        checkFlags4(false, false);
    }

    /**
     * Stores in register out the result of a logical shift left operation on register in.
     * Assume that both registers have the same size.
     */
    public void lsl(Register out, Register in, int n) {
        // TODO
//        boolean carryOut = false;
//        for(int i = 0; i < n; i++){
//            boolean carryIn = false;
//            carryOut = false;
//            for(int j = out.getSize() - 1; j > 0; j--){
//                carryOut = in.getBit(j);
//                out.setBit(j, carryIn);
//                carryIn = carryOut;
//            }
//        }

        for  (int i = 0; i < out.getSize(); i++){
            out.setBit(i, false);
        }
        if( n < out.getSize() ){
            for(int i = out.getSize() - 1; i >= n; i--){
                if(in.getBit(i)){
                    out.setBit(i-n, true);
                }
            }
        }
        boolean carryOut = in.getBit(n-1);

        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(carryOut);
        checkFlags4(in.getBit(0), out.getBit(0));
    }

    /**
     * Stores in register out the result of the arithmetic negation of in (two’s complement).
     * Assume that both registers have the same size.
     */
    public void neg(Register out, Register in) {
        // TODO


        // fazer o not e o add com 1

        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(false);
        checkFlags4(false, false);
    }

    /**
     * Implements a Ripple Carry Adder (manually handling carries) to compute out = in1 + in2.
     * Assume that all registers have the same size.
     */
    public void add(Register out, Register in1, Register in2) {
        // TODO
        boolean carryIn = false;
        boolean carryOut = false;
        boolean temResult = false;
        for(int i = 0; i < out.getSize(); i++){
            carryIn = carryOut;
            if(in1.getBit(i) == in2.getBit(i)){
                temResult = false;
            }
            if(temResult == carryIn){
                temResult = true;

            }
            if (in2.getBit(i) && in1.getBit(i) || temResult && carryIn) {
                carryOut = true;
            }
            else
                carryOut = false;
            out.setBit(i, temResult);
        }
        checkFlags1(out);
        checkFlags2(out);
        checkFlags3(carryOut);
        checkFlags4(carryIn, carryOut);
    }

    /**
     * Return the value of the Negative flag
     */
    public boolean negativeFlag() {
        // TODO
        return NZCV.getBit(0);
    }

    /**
     * Return the value of the Zero flag
     */
    public boolean zeroFlag() {
        // TODO
        return NZCV.getBit(1);
    }

    /**
     * Return the value of the Carry flag
     */
    public boolean carryFlag() {
        // TODO
        return NZCV.getBit(2);
    }

    /**
     * Return the value of the Overflow flag
     */
    public boolean overflowFlag() {
        // TODO
        return NZCV.getBit(3);
    }


    private void checkFlags1(Register out) {
        NZCV.setBit(0, out.getBit(0));

    }

    private void checkFlags2(Register out) {
        boolean zeroFlag = true;
        for(int i = 0; i < out.getSize(); i++){
            if (out.getBit(i)){
                zeroFlag = false;
            }
        }
        NZCV.setBit(1, zeroFlag);
    }

    private void checkFlags3(boolean carry) {
        NZCV.setBit(2, carry);
    }

    private void checkFlags4( boolean cIn, boolean cOut) {
        NZCV.setBit(3, cIn != cOut);
    }

}
