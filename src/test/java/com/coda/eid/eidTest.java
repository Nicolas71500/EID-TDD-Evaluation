package com.coda.eid;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class eidTest {
    @Test
    void eid_have_8_characters() {

    //Arrange
    String eid = "12345678";

    //Act
    boolean result = Eid.isvalidEid(eid);

    //Assert
    assertThat(result).isTrue();
    }

    @Test
    void eid_null_is_invalid() {
        //Arrange
        String eid = null;

        //Act
        boolean result = Eid.isvalidEid(eid);

        //Assert
        assertThat(result).isFalse();
    }

    @Test
    void empty_eid_is_invalid() {
        //Arrange
        String eid = "";

        //Act
        boolean result = Eid.isvalidEid(eid);

        //Assert
        assertThat(result).isFalse();
    }
}
