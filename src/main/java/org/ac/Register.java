package org.ac;

/**
 * Class that models a CPU general-purpose register, a fast access memory used to store data to be supplied
 * to instruction execution units, such as the ALU.
 */
public class Register {

    /**
     * Size of the general-purpose registers, by default.
     */
    public static final int GP_REGISTER_SIZE = 8;

    /**
     * The bit representation of the register's contents
     */
    final boolean[] bits;

    /**
     * Create a register with a given size
     */
    public Register(int size) {
        this.bits = new boolean[size];
    }

    /**
     * Create a register with the CPU's default register size
     */
    public Register() {
        this(GP_REGISTER_SIZE);
    }

    /**
     *  Sets the bit at position index to value.
     */
    public void setBit(int index, boolean value) {
        // TODO
        if( index <= -1 || index >= GP_REGISTER_SIZE ) {
            throw new IllegalArgumentException("index out of range");
        }
        else
            bits[index] = value;
    }

    /**
     * Returns the value of the bit at position index.
     */
    public boolean getBit(int index) {
        // TODO
        if( index < 0 || index >= GP_REGISTER_SIZE ) {
            throw new IllegalArgumentException("index out of range");
        }
        return bits[index];
    }

    /**
     * Stores an integer using an N-bit two’s complement representation.
     */
    public void set(int value) {
        // TODO

        if (value < 0)
            value = (int) Math.pow(2, GP_REGISTER_SIZE) + value;
        for (int i = GP_REGISTER_SIZE -1; i >= 0; i--) {
            setBit(i, value % 2 != 0);
            value = (value / 2);
        }
    }

    /**
     * Interprets the register contents as an unsigned integer.
     */
    public int getUnsignedInt() {
        // TODO
        int value = 0;
        for(int i = 0; i < GP_REGISTER_SIZE; i++) {
            if (getBit(GP_REGISTER_SIZE - i -1)) {
                value += (int) Math.pow(2, i);
            }
        }
            return value;
    }


    /**
     *  Interprets the register contents as a signed integer in two’s complement.
     */
    public int getInt() {
        // TODO
        int value = getUnsignedInt();
        if (!getBit(0))
            return value;
        else
            return -((int)Math.pow(2, GP_REGISTER_SIZE) - value);
    }

    /**
     * Returns a string containing the register contents organized in groups of 4 bits separated by spaces (e.g., 1111 1110).
     */
    @Override
    public String toString() {
        String s = "";
        for (int i = 0; i < this.bits.length; i++) {
            if(i%4 == 0 && i != 0 && i!=this.bits.length-1)
                s +=  " ";
            s += getBit(i) ? "1" : "0";
        }
        return s;
    }

    public int getSize(){ return GP_REGISTER_SIZE; }
}
