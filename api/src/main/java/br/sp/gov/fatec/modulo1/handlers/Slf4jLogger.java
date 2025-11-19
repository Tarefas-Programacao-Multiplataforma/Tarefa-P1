package br.sp.gov.fatec.modulo1.handlers;

import br.sp.gov.fatec.modulo1.services.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class Slf4jLogger implements Logger {

    private final org.slf4j.Logger logger = LoggerFactory.getLogger(Slf4jLogger.class);

    @Override
    public void debug(String msg, Object... args) {
        logger.debug(msg, args);
    }

    @Override
    public void info(String msg, Object... args) {
        logger.info(msg, args);
    }

    @Override
    public void warn(String msg, Object... args) {
        logger.warn(msg, args);
    }

    @Override
    public void error(String msg, Object... args) {
        logger.error(msg, args);
    }
}