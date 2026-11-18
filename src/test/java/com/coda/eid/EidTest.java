package com.coda.eid;


import org.junit.jupiter.api.Test;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class EidTest {
    public static Stream<Arguments> invalidEidNumbers() {
        return Stream.of(
                Arguments.of((Object) null),
                Arguments.of(""),
                Arguments.of("1980076"),
                Arguments.of("1980076123"),
                Arguments.of("1980076a"),
                Arguments.of("-1980076")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"09800760", "49800788"})
    void eid_with_unknown_sex_is_invalid(String eid) {
        //Act
        boolean result = Eid.isValid(eid);

        //Assert
        assertThat(result).isFalse();
    }


    @ParameterizedTest
    @MethodSource("invalidEidNumbers")
    void bad_eid_is_invalid(String eid) {
        //Act
        boolean result = Eid.isValid(eid);

        //Assert
        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345625", "20000113", "30099989", "10000797", "10000601"})
    void valid_eid_is_accepted(String eid) {
        //Act
        boolean result = Eid.isValid(eid);

        //Assert
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"19800074"})
    void eid_with_serial_number_000_is_invalid(String eid) {
        //Act
        boolean result = Eid.isValid(eid);

        //Assert
        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"19800768"})
    void eid_with_wrong_control_key_is_invalid(String eid) {
        //Act
        boolean result = Eid.isValid(eid);

        //Assert
        assertThat(result).isFalse();
    }
}
