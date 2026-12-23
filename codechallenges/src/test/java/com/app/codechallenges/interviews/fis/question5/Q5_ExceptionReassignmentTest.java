package com.app.codechallenges.interviews.fis.question5;

import com.app.codechallenges.interviews.fis.question5.Q5_ExceptionReassignment.NetworkError;
import com.app.codechallenges.interviews.fis.question5.Q5_ExceptionReassignment.TimeOutError;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Q5_ExceptionReassignmentTest {

    // Option a: no statement — throws the original NetworkError
    @Test
    void optionA_noStatement_throwsNetworkError() {
        assertThrows(NetworkError.class, Q5_ExceptionReassignment::processA);
    }

    // Option b: err = null — compiles but throws NullPointerException at runtime
    @Test
    void optionB_nullAssignment_compilesButThrowsNPE() {
        assertThrows(NullPointerException.class, Q5_ExceptionReassignment::processB);
    }

    // Option e: err = new NetworkError() — throws the reassigned NetworkError
    @Test
    void optionE_reassignNetworkError_throws() {
        NetworkError ex = assertThrows(NetworkError.class, Q5_ExceptionReassignment::processE);
        assertEquals("reassigned", ex.getMessage());
    }

    // Option f: err = new TimeOutError() — TimeOutError IS-A NetworkError
    @Test
    void optionF_reassignTimeOutError_throwsAsNetworkError() {
        NetworkError ex = assertThrows(NetworkError.class, Q5_ExceptionReassignment::processF);
        assertInstanceOf(TimeOutError.class, ex);
        assertEquals("timeout reassigned", ex.getMessage());
    }
}
