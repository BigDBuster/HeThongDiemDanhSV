package service;

import dao.DiemDanhDAO;
import java.util.ArrayList;
import model.DiemDanh;

public class DiemDanhService {

    // Tính tổng số buổi vắng
    public int tinhSoBuoiVang(String mssv) {

        DiemDanhDAO dao = new DiemDanhDAO();

        ArrayList<DiemDanh> list =
                dao.getDanhSachTheoMSSV(mssv);

        int vang = 0;
        int diTre = 0;

        for (DiemDanh dd : list) {

            if (dd.getTrangThai().equals("Vắng")) {

                vang++;
            }

            if (dd.getTrangThai().equals("Đi trễ")) {

                diTre++;
            }
        }

        // 2 đi trễ = 1 vắng
        vang += diTre / 2;

        return vang;
    }

    // Kiểm tra cấm thi
    public boolean camThi(String mssv) {

        int soBuoiVang =
                tinhSoBuoiVang(mssv);

        return soBuoiVang > 3;
    }
}