
package sistempakar;
public class Diagnosa {
    public String proses(int umur,String aktivitas){
        if(umur < 25 && aktivitas.equals("Ringan")) return "Kurang Aktif";
        if(aktivitas.equals("Sedang")) return "Sehat";
        return "Sangat Aktif";
    }
}
