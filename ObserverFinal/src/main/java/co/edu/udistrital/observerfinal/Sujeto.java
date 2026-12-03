package co.edu.udistrital.observerfinal;

public interface Sujeto {
    void suscribir(Observador o);
    void desuscribir(Observador o);
    String notificar();
}
