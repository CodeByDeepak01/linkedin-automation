package com.deepcode.linkedinautomation.util;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Pageable;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

class PaginationUtilTest {

    @Test
    void validPaginationShouldCreatePageable() {

        Pageable pageable = PaginationUtil.createPageable(
                0, 10, "attemptedAt", "desc"
        );

        assertEquals(0, pageable.getPageNumber());
        assertEquals(10, pageable.getPageSize());
    }

    @Test
    void negativePageShouldThrowException() {

        assertThrows(
                ResponseStatusException.class,
                () -> PaginationUtil.createPageable(
                        -1, 10, "attemptedAt", "desc"
                )
        );
    }

    @Test
    void zeroSizeShouldThrowException() {

        assertThrows(
                ResponseStatusException.class,
                () -> PaginationUtil.createPageable(
                        0, 0, "attemptedAt", "desc"
                )
        );
    }

    @Test
    void invalidSortFieldShouldThrowException() {

        assertThrows(
                ResponseStatusException.class,
                () -> PaginationUtil.createPageable(
                        0, 10, "password", "desc"
                )
        );
    }
}