import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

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
        setNoHp(noHp);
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

    public LocalDate getTanggalMasuk() {

        return tanggalMasuk;
    }

    public Kamar getKamar() {

        return kamar;
    }

    public void pindahKamar(Kamar baru) {

        this.kamar = baru;
    }

    @Override
    public String toString() {
        return id + " - " + nama;
    }

    public void setNama(String nama) throws DataInvalidException {
        if (nama == null || nama.trim().isEmpty()) {
            throw new DataInvalidException("Nama penghuni tidak boleh kosong");
        }
        this.nama = nama.trim();
    }
    public void setNoHp(String noHp) throws DataInvalidException {
        if (noHp == null || !noHp.matches("\\d{8,15}")) {
            throw new DataInvalidException("No HP harus berupa angka (8-15 digit).");
        }
        this.noHp = noHp;
    }

}