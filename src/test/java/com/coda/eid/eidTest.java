package com.coda.eid;


import org.junit.jupiter.api.Test;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class eidTest {
    public static Stream<Arguments> invalidEidNumbers() {
        return Stream.of(
                Arguments.of((Object) null),
                Arguments.of("")
        );
    }

    @ParameterizedTest
    @MethodSource("invalidEidNumbers")
    void should_not_parse_invalid_numbers(String eid) {
        //Act
        boolean result = Eid.isvalidEid(eid);

        //Assert
        assertThat(result).isFalse();
    }

    @Test
    void valid_eid_is_accepted() {
        //Arrange
        String eid = "12345625";

        //Act
        boolean result = Eid.isvalidEid(eid);

        //Assert
        assertThat(result).isTrue();
    }
}
