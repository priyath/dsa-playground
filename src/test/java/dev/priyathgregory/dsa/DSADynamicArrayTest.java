package dev.priyathgregory.dsa;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class DSADynamicArrayTest {

    @Test
    void size_is_zero_on_new_instance() {
        DSADynamicArray arr = new DSADynamicArray(2);
        assertThat(arr.getSize()).isZero();
    }

    @Test
    void append_increases_size_on_new_instance() {
        DSADynamicArray arr = new DSADynamicArray(5);

        arr.append(1);
        arr.append(2);
        arr.append(3);

        assertThat(arr.getSize()).isEqualTo(3);
        assertThat(arr.getAt(0)).isEqualTo(1);
        assertThat(arr.getAt(1)).isEqualTo(2);
        assertThat(arr.getAt(2)).isEqualTo(3);
    }


}
