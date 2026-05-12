public class Sismos {
    private String region;
    private String epicentro;
    private float magnitud;

    public Sismos(String region, String epicentro, float magnitud) throws SismoInvalidoException {

        if (region == null || epicentro == null) {
            throw new SismoInvalidoException("Region o epicentro invalido");
        }

        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }


    public String toString() {
        return "Region: " + region + " | Epicentro: " + epicentro + " | Magintud: " + magnitud;
    }
}
