public class HandPhone {

    // atribut
    String jenis_hp;
    int tahun_pembuatan;

    // method untuk mengisi data
    public void setDataHP(String jenis_hp, int tahun_pembuatan){
        this.jenis_hp = jenis_hp;
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // method getter jenis hp
    public String getJenisHP(){
        return jenis_hp;
    }
 
    // method getter tahun pembuatan
    public int getTahunPembuatan(){
        return tahun_pembuatan;
    }

    // method main
    public static void main(String[] args){

        HandPhone hp = new HandPhone();

        hp.setDataHP("Samsung", 2022);

        System.out.println("Jenis HP : " + hp.getJenisHP());
        System.out.println("Tahun Pembuatan : " + hp.getTahunPembuatan());

    }
}