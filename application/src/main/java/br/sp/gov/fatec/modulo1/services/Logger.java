package br.sp.gov.fatec.modulo1.services;

public interface Logger {
    void debug(String msg, Object... args);
    void info(String msg, Object... args);
    void warn(String msg, Object... args);
    void error(String msg, Object... args);
}
