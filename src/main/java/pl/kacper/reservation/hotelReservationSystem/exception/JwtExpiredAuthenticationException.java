package pl.kacper.reservation.hotelReservationSystem.exception;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.AuthenticationException;

public class JwtExpiredAuthenticationException extends AuthenticationException {

    public JwtExpiredAuthenticationException(@Nullable String msg, Throwable cause) {
        super(msg, cause);
    }
}
