-- Du lieu mau de thu nghiem ung dung QLDiem.
-- Chay sau QLDiem_schema.sql. INSERT IGNORE cho phep chay lai an toan.
USE qldiem;

INSERT IGNORE INTO khoa(ma_khoa, ten_khoa) VALUES
('CNTT', 'Công nghệ thông tin'),
('QTKD', 'Quản trị kinh doanh');

INSERT IGNORE INTO nganh(ma_nganh, ten_nganh, ma_khoa) VALUES
('HTTT', 'Hệ thống thông tin', 'CNTT'),
('KTPM', 'Kỹ thuật phần mềm', 'CNTT'),
('QTKD', 'Quản trị kinh doanh', 'QTKD');

INSERT IGNORE INTO khoa_hoc(ma_khoa_hoc, nam_bat_dau, nam_ket_thuc) VALUES
('K2024', 2024, 2028), ('K2025', 2025, 2029), ('K2026', 2026, 2030);

INSERT IGNORE INTO lop(ma_lop, ten_lop, ma_nganh, ma_khoa_hoc) VALUES
('HTTT-K2026', 'Hệ thống thông tin K2026', 'HTTT', 'K2026'),
('KTPM-K2026', 'Kỹ thuật phần mềm K2026', 'KTPM', 'K2026'),
('QTKD-K2026', 'Quản trị kinh doanh K2026', 'QTKD', 'K2026');

INSERT IGNORE INTO giang_vien(ma_gv, ho_ten, email, sdt) VALUES
('GV001', 'Nguyễn Minh Anh', 'minhanh@example.edu.vn', '0901000001'),
('GV002', 'Trần Quốc Bảo', 'quocbao@example.edu.vn', '0901000002'),
('GV003', 'Lê Thu Hà', 'thuha@example.edu.vn', '0901000003');

INSERT IGNORE INTO mon_hoc(ma_mon, ten_mon, so_tin_chi, tong_so_buoi, trong_so_cc, trong_so_gk, trong_so_ck) VALUES
('CS101', 'Nhập môn lập trình', 3, 15, 10, 30, 60),
('CS102', 'Cơ sở dữ liệu', 3, 15, 10, 30, 60),
('CS103', 'Cấu trúc dữ liệu và giải thuật', 4, 15, 10, 30, 60),
('CS104', 'Phân tích thiết kế hệ thống', 3, 15, 10, 30, 60),
('BA101', 'Nguyên lý quản trị', 3, 15, 10, 30, 60);

INSERT IGNORE INTO khung_ctdt(ma_nganh, ma_khoa_hoc, ma_mon, loai_mon, hoc_ky_du_kien) VALUES
('HTTT','K2026','CS101','BAT_BUOC',1), ('HTTT','K2026','CS102','BAT_BUOC',2),
('HTTT','K2026','CS103','BAT_BUOC',2), ('HTTT','K2026','CS104','TU_CHON',3),
('KTPM','K2026','CS101','BAT_BUOC',1), ('KTPM','K2026','CS103','BAT_BUOC',2),
('KTPM','K2026','CS104','TU_CHON',3), ('QTKD','K2026','BA101','BAT_BUOC',1);

INSERT IGNORE INTO yeu_cau_tot_nghiep(ma_nganh, ma_khoa_hoc, tc_bat_buoc, tc_tu_chon, gpa_toi_thieu) VALUES
('HTTT','K2026',10,3,2.00), ('KTPM','K2026',7,3,2.00), ('QTKD','K2026',3,0,2.00);

INSERT IGNORE INTO hoc_ky(ma_hk, ten_hk, nam_hoc, da_dong_so) VALUES
('2026_1', 'Học kỳ 1', '2026-2027', 0),
('2026_2', 'Học kỳ 2', '2026-2027', 0);

INSERT INTO cau_hinh(ten_cau_hinh, gia_tri, mo_ta) VALUES
('NGUONG_NGHI', '20', 'Ty le % vang toi da, vuot qua se bi cam thi'),
('NAM_HOC_HIEN_TAI', '2026-2027', 'Nam hoc dang hien thi tren trang chu')
ON DUPLICATE KEY UPDATE gia_tri=VALUES(gia_tri), mo_ta=VALUES(mo_ta);

INSERT IGNORE INTO lop_hoc_phan(ma_lhp, ma_mon, ma_hk, ma_gv, si_so) VALUES
('LHP_CS101_261', 'CS101', '2026_1', 'GV001', 8),
('LHP_CS102_261', 'CS102', '2026_1', 'GV002', 8),
('LHP_CS103_261', 'CS103', '2026_1', 'GV001', 8),
('LHP_BA101_261', 'BA101', '2026_1', 'GV003', 0);

INSERT IGNORE INTO sinh_vien(ma_sv, ho_ten, ngay_sinh, gioi_tinh, email, sdt, dia_chi, ma_lop, trang_thai) VALUES
('SV26001','Nguyễn An Bình','2007-02-14','NAM','sv26001@example.edu.vn','0912000001','Hà Nội','HTTT-K2026','DANG_HOC'),
('SV26002','Trần Bảo Châu','2007-05-21','NU','sv26002@example.edu.vn','0912000002','Hải Phòng','HTTT-K2026','DANG_HOC'),
('SV26003','Lê Minh Đức','2007-08-09','NAM','sv26003@example.edu.vn','0912000003','Đà Nẵng','HTTT-K2026','DANG_HOC'),
('SV26004','Phạm Gia Hân','2007-11-30','NU','sv26004@example.edu.vn','0912000004','Hồ Chí Minh','HTTT-K2026','DANG_HOC'),
('SV26005','Võ Hoàng Long','2007-01-18','NAM','sv26005@example.edu.vn','0912000005','Cần Thơ','HTTT-K2026','DANG_HOC'),
('SV26006','Đặng Thu Mai','2007-04-03','NU','sv26006@example.edu.vn','0912000006','Huế','HTTT-K2026','DANG_HOC'),
('SV26007','Bùi Nhật Nam','2007-06-27','NAM','sv26007@example.edu.vn','0912000007','Quảng Ninh','HTTT-K2026','DANG_HOC'),
('SV26008','Hoàng Khánh Vy','2007-09-12','NU','sv26008@example.edu.vn','0912000008','Nghệ An','HTTT-K2026','DANG_HOC'),
('SV26009','Đỗ Thành Đạt','2007-03-11','NAM','sv26009@example.edu.vn','0912000009','Hà Nội','KTPM-K2026','DANG_HOC'),
('SV26010','Nguyễn Ngọc Lan','2007-12-02','NU','sv26010@example.edu.vn','0912000010','Hải Dương','QTKD-K2026','DANG_HOC');

-- Tao bang diem rong de man hinh nhap diem hien du danh sach sinh vien.
INSERT IGNORE INTO bang_diem(ma_lhp, ma_sv)
SELECT l.ma_lhp, sv.ma_sv FROM lop_hoc_phan l CROSS JOIN sinh_vien sv
WHERE l.ma_lhp IN ('LHP_CS101_261','LHP_CS102_261','LHP_CS103_261')
  AND sv.ma_lop='HTTT-K2026' AND sv.trang_thai='DANG_HOC';

-- Mot so ket qua mau de trang chu co du lieu GPA va bao cao.
UPDATE bang_diem SET diem_cc=9.0, diem_gk=8.5, diem_ck=9.0, diem_tk=8.85, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26001' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.5, diem_gk=8.0, diem_ck=8.5, diem_tk=8.35, diem_chu='B+', diem_he4=3.5 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26002' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.0, diem_gk=7.5, diem_ck=8.0, diem_tk=7.85, diem_chu='B', diem_he4=3.0 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26003' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=9.0, diem_gk=9.0, diem_ck=9.5, diem_tk=9.30, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26004' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=7.0, diem_gk=6.5, diem_ck=7.0, diem_tk=6.85, diem_chu='C+', diem_he4=2.5 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26005' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.0, diem_gk=8.5, diem_ck=8.0, diem_tk=8.15, diem_chu='B+', diem_he4=3.5 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26006' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=6.0, diem_gk=5.5, diem_ck=6.0, diem_tk=5.85, diem_chu='C', diem_he4=2.0 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26007' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=9.0, diem_gk=8.0, diem_ck=8.5, diem_tk=8.40, diem_chu='B+', diem_he4=3.5 WHERE ma_lhp='LHP_CS101_261' AND ma_sv='SV26008' AND diem_tk IS NULL;

-- Mot phan diem o cac lop hoc phan khac de moi giang vien co du lieu xem thu.
INSERT IGNORE INTO bang_diem(ma_lhp, ma_sv)
SELECT 'LHP_CS102_261', ma_sv FROM sinh_vien WHERE ma_sv IN ('SV26001','SV26002','SV26003','SV26004');
INSERT IGNORE INTO bang_diem(ma_lhp, ma_sv)
SELECT 'LHP_CS103_261', ma_sv FROM sinh_vien WHERE ma_sv IN ('SV26001','SV26002','SV26005','SV26006');
INSERT IGNORE INTO bang_diem(ma_lhp, ma_sv) VALUES ('LHP_BA101_261','SV26010');

UPDATE bang_diem SET diem_cc=8.0, diem_gk=8.5, diem_ck=9.0, diem_tk=8.75, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS102_261' AND ma_sv='SV26001' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=9.0, diem_gk=7.5, diem_ck=8.0, diem_tk=7.95, diem_chu='B', diem_he4=3.0 WHERE ma_lhp='LHP_CS102_261' AND ma_sv='SV26002' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=7.5, diem_gk=8.0, diem_ck=7.5, diem_tk=7.65, diem_chu='B', diem_he4=3.0 WHERE ma_lhp='LHP_CS102_261' AND ma_sv='SV26003' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=9.5, diem_gk=9.0, diem_ck=9.0, diem_tk=9.05, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS102_261' AND ma_sv='SV26004' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.0, diem_gk=7.0, diem_ck=8.0, diem_tk=7.70, diem_chu='B', diem_he4=3.0 WHERE ma_lhp='LHP_CS103_261' AND ma_sv='SV26001' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.5, diem_gk=9.0, diem_ck=8.5, diem_tk=8.65, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS103_261' AND ma_sv='SV26002' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=7.0, diem_gk=7.5, diem_ck=7.0, diem_tk=7.15, diem_chu='B', diem_he4=3.0 WHERE ma_lhp='LHP_CS103_261' AND ma_sv='SV26005' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=9.0, diem_gk=8.0, diem_ck=9.0, diem_tk=8.70, diem_chu='A', diem_he4=4.0 WHERE ma_lhp='LHP_CS103_261' AND ma_sv='SV26006' AND diem_tk IS NULL;
UPDATE bang_diem SET diem_cc=8.5, diem_gk=8.0, diem_ck=8.0, diem_tk=8.05, diem_chu='B+', diem_he4=3.5 WHERE ma_lhp='LHP_BA101_261' AND ma_sv='SV26010' AND diem_tk IS NULL;

-- Diem danh 15 buoi mau; moi sinh vien vang 0-3 buoi.
INSERT IGNORE INTO diem_danh(ma_lhp, ma_sv, buoi_so, ngay_hoc, trang_thai)
SELECT b.ma_lhp, b.ma_sv, n.buoi_so, DATE_ADD('2026-09-07', INTERVAL (n.buoi_so-1)*7 DAY),
       CASE WHEN b.ma_sv='SV26007' AND n.buoi_so IN (2,5,8,11) THEN 'VANG_KHONG_PHEP'
            WHEN b.ma_sv='SV26005' AND n.buoi_so IN (4,9) THEN 'VANG_CO_PHEP'
            WHEN b.ma_sv='SV26003' AND n.buoi_so=6 THEN 'VANG_CO_PHEP'
            ELSE 'CO_MAT' END
FROM bang_diem b
CROSS JOIN (
  SELECT 1 buoi_so UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5
  UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15
) n
WHERE b.ma_lhp='LHP_CS101_261';

INSERT IGNORE INTO tai_khoan(ten_dn, mat_khau, vai_tro, ma_gv, kich_hoat) VALUES
('giangvien', SHA2('giangvien123',256), 'GIANG_VIEN', 'GV001', 1),
('giangvien2', SHA2('giangvien123',256), 'GIANG_VIEN', 'GV002', 1),
('giangvien3', SHA2('giangvien123',256), 'GIANG_VIEN', 'GV003', 1),
('giaovu', SHA2('giaovu123',256), 'GIAO_VU', NULL, 1);



