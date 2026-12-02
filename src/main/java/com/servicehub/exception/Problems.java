package com.servicehub.exception;

import java.net.URI;
import java.util.Locale;
import org.springframework.http.*;

public class Problems {
    public static ProblemDetail create(HttpStatus status, String message, String path) {
        var problem = ProblemDetail.forStatusAndDetail(status, message);
        problem.setType(URI.create("/problems/" + status.name().toLowerCase(Locale.ROOT).replace('_','-')));
        problem.setInstance(URI.create(path));
        return problem;
    }
}
