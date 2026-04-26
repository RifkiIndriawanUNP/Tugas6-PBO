public class Lingkaran extends BangunDatar {
    float jari_jari;

    public Lingkaran (float jari_jari){
        this.jari_jari = jari_jari;
    }

    @Override
    float getLuas(){
        return (float)3.14 *jari_jari * jari_jari;
    }
}
