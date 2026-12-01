import java.time.LocalDate;

public class Penghuni {
    private String nama;
    private String noHp;
    private final String id;
    private final LocalDate tanggalMasuk;

    public Penghuni(String id, String nama, String noHp, LocalDate tanggalMasuk)
            throws DataInvalidException {
        this.id = id;
        this.tanggalMasuk = tanggalMasuk;
        setNama(nama);
        setNoHP(noHp);
    }

    public long getLamaTinggalBulan{
        return ChronoUnit.MONTHS.between(tanggalMasuk, LocalDate.now());
    }
    public String getNama() {
        return nama;
    }
    public String getId{
        return id;
    }
    public String getNoHp() {
        return noHp;
    }
    

}