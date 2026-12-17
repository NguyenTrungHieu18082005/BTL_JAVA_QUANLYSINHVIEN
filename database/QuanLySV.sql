-- Cơ sở dữ liệu dự án Quản lý sinh viên (MySQL 8.0 trở lên)

CREATE DATABASE IF NOT EXISTS `java` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `java`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `khoa`;
CREATE TABLE `khoa` (
  `ma_khoa` varchar(10) NOT NULL,
  `ten_khoa` varchar(100) NOT NULL,
  PRIMARY KEY (`ma_khoa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `khoa` VALUES
('AI','Trí tuệ nhân tạo'),
('CNTT','Công nghệ thông tin'),
('HTTT','Hệ thống thông tin'),
('KT','Kế toán'),
('LGT','Logictic');

DROP TABLE IF EXISTS `lop`;
CREATE TABLE `lop` (
  `ma_lop` varchar(10) NOT NULL,
  `ten_lop` varchar(100) NOT NULL,
  `ma_khoa` varchar(10) NOT NULL,
  `si_so` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`ma_lop`),
  UNIQUE KEY `ma_lop` (`ma_lop`,`ma_khoa`),
  KEY `ma_khoa` (`ma_khoa`),
  CONSTRAINT `lop_ibfk_1` FOREIGN KEY (`ma_khoa`) REFERENCES `khoa` (`ma_khoa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `lop` VALUES
('KT3501','Kế toán 3501','KT',40),
('KT3601','Kế toán 3601','KT',40),
('KT3602','Kế toán 3602','KT',40),
('KT3701','Kế toán 3701','KT',40),
('LG3501','Logistics 3501','LGT',40),
('LG3601','Logistics 3601','LGT',40),
('LG3602','Logistics 3602','LGT',40),
('LG3701','Logistics 3701','LGT',40),
('TE3501','Hệ thống thông tin 3501','HTTT',40),
('TE3601','Hệ thống thông tin 3601','HTTT',40),
('TE3602','Hệ thống thông tin 3602','HTTT',40),
('TE3701','Hệ thống thông tin 3701','HTTT',40),
('TI 3601','Trí tuệ nhân tạo 3601','AI',40),
('TI 3602','Trí tuệ nhân tạo 3602','AI',40),
('TI3501','Trí tuệ nhân tạo 3501','AI',40),
('TI3701','Trí tuệ nhân tạo 3701','AI',40),
('TT3501','Công nghệ thông tin 3501','CNTT',40),
('TT3601','Cong Nghe Thong Tin 3601','CNTT',40),
('TT3602','Cong Nghe Thong Tin 3602','CNTT',40),
('TT3701','Công nghệ thông tin 3701','CNTT',40);

DROP TABLE IF EXISTS `hoc_phan`;
CREATE TABLE `hoc_phan` (
  `ma_hp` varchar(10) NOT NULL,
  `ten_hp` varchar(100) NOT NULL,
  `so_tin_chi` int NOT NULL,
  `ma_khoa` varchar(10) NOT NULL,
  PRIMARY KEY (`ma_hp`),
  KEY `ma_khoa` (`ma_khoa`),
  CONSTRAINT `hoc_phan_ibfk_1` FOREIGN KEY (`ma_khoa`) REFERENCES `khoa` (`ma_khoa`),
  CONSTRAINT `hoc_phan_chk_1` CHECK ((`so_tin_chi` between 1 and 10))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `hoc_phan` VALUES
('AC101','Nguyên lý kế toán',3,'KT'),
('AC210','Kế toán tài chính 1',3,'KT'),
('AC220','Kế toán tài chính 2',3,'KT'),
('AC310','Kế toán quản trị',3,'KT'),
('AC320','Kiểm toán căn bản',3,'KT'),
('AC330','Kế toán thuế',2,'KT'),
('AI101','Nhập môn trí tuệ nhân tạo',3,'AI'),
('AI120','Đại số tuyến tính',3,'AI'),
('AI130','Xác suất thống kê',3,'AI'),
('AI210','Lập trình Python',3,'AI'),
('AI310','Học máy',4,'AI'),
('AI320','Học sâu',3,'AI'),
('AI330','Xử lý ngôn ngữ tự nhiên',3,'AI'),
('CS101','Nhập môn lập trình',3,'CNTT'),
('CS121','Cấu trúc dữ liệu và giải thuật',4,'CNTT'),
('CS210','Cơ sở dữ liệu',3,'CNTT'),
('CS223','Lập trình Java',3,'CNTT'),
('CS224','Lập trình Web',3,'CNTT'),
('CS310','Mạng máy tính',3,'CNTT'),
('CS320','Hệ điều hành',3,'CNTT'),
('CS330','Công nghệ phần mềm',3,'CNTT'),
('GE232','Tiếng anh trung cấp 2',2,'CNTT'),
('IS101','Nhập môn hệ thống thông tin',2,'HTTT'),
('IS210','Phân tích thiết kế hệ thống',3,'HTTT'),
('IS220','Quản trị cơ sở dữ liệu',3,'HTTT'),
('IS310','Hệ thống ERP',3,'HTTT'),
('IS320','Thương mại điện tử',3,'HTTT'),
('IS330','Kho dữ liệu',3,'HTTT'),
('IS430','BlockChain',3,'AI'),
('LG101','Nhập môn Logistics',2,'LGT'),
('LG210','Quản trị chuỗi cung ứng',3,'LGT'),
('LG220','Vận tải và giao nhận',3,'LGT'),
('LG230','Quản trị kho hàng',3,'LGT'),
('LG310','Nghiệp vụ hải quan',3,'LGT'),
('LG320','Logistics quốc tế',3,'LGT');

DROP TABLE IF EXISTS `lop_hoc_phan`;
CREATE TABLE `lop_hoc_phan` (
  `ma_lhp` varchar(15) NOT NULL,
  `ten_lhp` varchar(100) NOT NULL DEFAULT '',
  `ma_hp` varchar(10) NOT NULL,
  `ten_gv` varchar(100) DEFAULT NULL,
  `si_so_toi_da` int NOT NULL DEFAULT '40',
  `thoi_gian_hoc` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`ma_lhp`),
  UNIQUE KEY `ma_lhp` (`ma_lhp`,`ma_hp`),
  KEY `ma_hp` (`ma_hp`),
  CONSTRAINT `lop_hoc_phan_ibfk_1` FOREIGN KEY (`ma_hp`) REFERENCES `hoc_phan` (`ma_hp`),
  CONSTRAINT `lop_hoc_phan_chk_1` CHECK ((`si_so_toi_da` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `lop_hoc_phan` VALUES
('261AC10101','Nguyên lý kế toán.01','AC101','Nguyễn Đức Long',40,'Thứ 2, ca 1-3'),
('261AC10102','Nguyên lý kế toán.02','AC101','Nguyễn Hồng Nhung',40,'Thứ 2, ca 7-9'),
('261AC21001','Kế toán tài chính 1.01','AC210','Nguyễn Văn An',30,'Thứ 4, ca 4-6'),
('261AC21002','Kế toán tài chính 1.02','AC210','Bùi Việt Hoàng',30,'Thứ 7, ca 1-3'),
('261AC22001','Kế toán tài chính 2.01','AC220','Nguyễn Đức Long',50,'Thứ 3, ca 4-6'),
('261AC22002','Kế toán tài chính 2.02','AC220','Nguyễn Hồng Nhung',30,'Thứ 6, ca 7-9'),
('261AC31001','Kế toán quản trị.01','AC310','Nguyễn Văn An',30,'Thứ 5, ca 4-6'),
('261AC31002','Kế toán quản trị.02','AC310','Bùi Việt Hoàng',50,'Thứ 5, ca 7-9'),
('261AC32001','Kiểm toán căn bản.01','AC320','Nguyễn Đức Long',40,'Thứ 3, ca 7-9'),
('261AC32002','Kiểm toán căn bản.02','AC320','Nguyễn Hồng Nhung',50,'Thứ 7, ca 4-6'),
('261AC33001','Kế toán thuế.01','AC330','Nguyễn Văn An',30,'Thứ 2, ca 4-6'),
('261AC33002','Kế toán thuế.02','AC330','Bùi Việt Hoàng',40,'Thứ 2, ca 4-6'),
('261AI10101','Nhập môn trí tuệ nhân tạo.01','AI101','Phạm Tuấn Anh',30,'Thứ 4, ca 1-3'),
('261AI10102','Nhập môn trí tuệ nhân tạo.02','AI101','Nguyễn Mai Hương',50,'Thứ 6, ca 1-3'),
('261AI12001','Đại số tuyến tính.01','AI120','Trần Phương Thảo',50,'Thứ 2, ca 1-3'),
('261AI12002','Đại số tuyến tính.02','AI120','Đặng Nhật Minh',50,'Thứ 7, ca 7-9'),
('261AI13001','Xác suất thống kê.01','AI130','Phạm Tuấn Anh',50,'Thứ 4, ca 4-6'),
('261AI13002','Xác suất thống kê.02','AI130','Nguyễn Mai Hương',50,'Thứ 4, ca 7-9'),
('261AI21001','Lập trình Python.01','AI210','Trần Phương Thảo',50,'Thứ 5, ca 4-6'),
('261AI21002','Lập trình Python.02','AI210','Đặng Nhật Minh',50,'Thứ 5, ca 1-3'),
('261AI31001','Học máy.01','AI310','Phạm Tuấn Anh',40,'Thứ 4, ca 7-9'),
('261AI31002','Học máy.02','AI310','Nguyễn Mai Hương',40,'Thứ 7, ca 4-6'),
('261AI32001','Học sâu.01','AI320','Trần Phương Thảo',50,'Thứ 7, ca 4-6'),
('261AI32002','Học sâu.02','AI320','Đặng Nhật Minh',30,'Thứ 6, ca 7-9'),
('261AI33001','Xử lý ngôn ngữ tự nhiên.01','AI330','Phạm Tuấn Anh',50,'Thứ 2, ca 7-9'),
('261AI33002','Xử lý ngôn ngữ tự nhiên.02','AI330','Nguyễn Mai Hương',50,'Thứ 6, ca 7-9'),
('261CS10101','Nhập môn lập trình.01','CS101','Ngô Diệu Linh',40,'Thứ 3, ca 7-9'),
('261CS10102','Nhập môn lập trình.02','CS101','Dương Anh Quân',50,'Thứ 7, ca 1-3'),
('261CS12101','Cấu trúc dữ liệu và giải thuật.01','CS121','Phan Trung Kiên',40,'Thứ 3, ca 1-3'),
('261CS12102','Cấu trúc dữ liệu và giải thuật.02','CS121','Ngô Quỳnh Chi',50,'Thứ 2, ca 4-6'),
('261CS21001','Cơ sở dữ liệu.01','CS210','Ngô Diệu Linh',30,'Thứ 4, ca 4-6'),
('261CS21002','Cơ sở dữ liệu.02','CS210','Dương Anh Quân',40,'Thứ 2, ca 4-6'),
('261CS22301','Lập trình java.01','CS223','Nguyễn Quốc Việt',40,'Thứ 3, ca 7-10'),
('261CS22302','Lập trình Java.02','CS223','Nguyễn Quốc Việt',40,'thứ 5, ca 4-6'),
('261CS22401','Lập trình Web.01','CS224','Phan Trung Kiên',40,'Thứ 4, ca 1-3'),
('261CS22402','Lập trình Web.02','CS224','Ngô Quỳnh Chi',40,'Thứ 6, ca 7-9'),
('261CS31001','Mạng máy tính.01','CS310','Ngô Diệu Linh',30,'Thứ 2, ca 7-9'),
('261CS31002','Mạng máy tính.02','CS310','Dương Anh Quân',50,'Thứ 5, ca 7-9'),
('261CS32001','Hệ điều hành.01','CS320','Phan Trung Kiên',50,'Thứ 5, ca 1-3'),
('261CS32002','Hệ điều hành.02','CS320','Ngô Quỳnh Chi',30,'Thứ 3, ca 7-9'),
('261CS33001','Công nghệ phần mềm.01','CS330','Ngô Diệu Linh',40,'Thứ 6, ca 1-3'),
('261CS33002','Công nghệ phần mềm.02','CS330','Dương Anh Quân',50,'Thứ 3, ca 7-9'),
('261GE23203','Tiếng anh trung cấp 2.03','GE232','Lê Anh Thư',40,'thứ 2, ca 7-10'),
('261GE23204','Tiếng anh trung cấp 2.04','GE232','Nguyễn Thu Hiền',40,'thứ 3 , ca 5-7'),
('261IS10101','Nhập môn hệ thống thông tin.01','IS101','Vũ Thu Trang',30,'Thứ 2, ca 1-3'),
('261IS10102','Nhập môn hệ thống thông tin.02','IS101','Lê Quang Dũng',40,'Thứ 2, ca 1-3'),
('261IS21001','Phân tích thiết kế hệ thống.01','IS210','Bùi Thùy Dung',50,'Thứ 6, ca 1-3'),
('261IS21002','Phân tích thiết kế hệ thống.02','IS210','Hoàng Mạnh Cường',30,'Thứ 7, ca 1-3'),
('261IS22001','Quản trị cơ sở dữ liệu.01','IS220','Vũ Thu Trang',30,'Thứ 3, ca 7-9'),
('261IS22002','Quản trị cơ sở dữ liệu.02','IS220','Lê Quang Dũng',40,'Thứ 2, ca 7-9'),
('261IS31001','Hệ thống ERP.01','IS310','Bùi Thùy Dung',50,'Thứ 4, ca 1-3'),
('261IS31002','Hệ thống ERP.02','IS310','Hoàng Mạnh Cường',50,'Thứ 2, ca 7-9'),
('261IS32001','Thương mại điện tử.01','IS320','Vũ Thu Trang',40,'Thứ 6, ca 4-6'),
('261IS32002','Thương mại điện tử.02','IS320','Lê Quang Dũng',30,'Thứ 3, ca 4-6'),
('261IS33001','Kho dữ liệu.01','IS330','Bùi Thùy Dung',40,'Thứ 3, ca 7-9'),
('261IS33002','Kho dữ liệu.02','IS330','Hoàng Mạnh Cường',50,'Thứ 3, ca 1-3'),
('261IS43001','BlockChain.01','IS430','Lê Phê Đô',40,'thứ 7, ca 1-3'),
('261IS43002','BlockChain.02','IS430','Lê Phê Đô',40,'thứ 5, ca 8-12'),
('261LG10101','Nhập môn Logistics.01','LG101','Ngô Thu Trang',40,'Thứ 7, ca 7-9'),
('261LG10102','Nhập môn Logistics.02','LG101','Phạm Thị Hà',30,'Thứ 5, ca 7-9'),
('261LG21001','Quản trị chuỗi cung ứng.01','LG210','Trần Mạnh Cường',30,'Thứ 4, ca 4-6'),
('261LG21002','Quản trị chuỗi cung ứng.02','LG210','Đỗ Đức Long',30,'Thứ 2, ca 7-9'),
('261LG22001','Vận tải và giao nhận.01','LG220','Ngô Thu Trang',40,'Thứ 3, ca 1-3'),
('261LG22002','Vận tải và giao nhận.02','LG220','Phạm Thị Hà',50,'Thứ 7, ca 7-9'),
('261LG23001','Quản trị kho hàng.01','LG230','Trần Mạnh Cường',50,'Thứ 2, ca 1-3'),
('261LG23002','Quản trị kho hàng.02','LG230','Đỗ Đức Long',50,'Thứ 6, ca 1-3'),
('261LG31001','Nghiệp vụ hải quan.01','LG310','Ngô Thu Trang',40,'Thứ 4, ca 4-6'),
('261LG31002','Nghiệp vụ hải quan.02','LG310','Phạm Thị Hà',40,'Thứ 2, ca 1-3'),
('261LG32001','Logistics quốc tế.01','LG320','Trần Mạnh Cường',30,'Thứ 5, ca 4-6'),
('261LG32002','Logistics quốc tế.02','LG320','Đỗ Đức Long',30,'Thứ 5, ca 7-9');

DROP TABLE IF EXISTS `sinh_vien`;
CREATE TABLE `sinh_vien` (
  `ma_sv` varchar(15) NOT NULL,
  `ho_ten` varchar(100) NOT NULL,
  `khoa_hoc` int NOT NULL,
  `ngay_sinh` date NOT NULL,
  `ma_khoa` varchar(10) NOT NULL,
  `ma_lop` varchar(10) NOT NULL,
  `email` varchar(100) NOT NULL,
  `mat_khau` varchar(64) NOT NULL,
  PRIMARY KEY (`ma_sv`),
  UNIQUE KEY `email` (`email`),
  KEY `ma_khoa` (`ma_khoa`),
  KEY `ma_lop` (`ma_lop`,`ma_khoa`),
  CONSTRAINT `sinh_vien_ibfk_1` FOREIGN KEY (`ma_khoa`) REFERENCES `khoa` (`ma_khoa`),
  CONSTRAINT `sinh_vien_ibfk_2` FOREIGN KEY (`ma_lop`, `ma_khoa`) REFERENCES `lop` (`ma_lop`, `ma_khoa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `sinh_vien` VALUES
('A43001','Lê Văn An',35,'2004-01-13','CNTT','TT3501','A43001@thanglong.edu.vn','3ffbe0cc45660b8ad6f5c85e290f8b17ab27ff393f6e191a2d45a12c5172bd35'),
('A43002','Vũ Trung Kiên',35,'2004-05-24','CNTT','TT3501','A43002@thanglong.edu.vn','907458d7a0a308ebb7d15669ae1a128a71f68d7af71cdf00a74587eb3678a2a3'),
('A43003','Đỗ Ngọc Anh',35,'2004-12-21','CNTT','TT3501','A43003@thanglong.edu.vn','488b867312e176ee8449b9ed2d0bf22fb19ebedda1cf62af7655ce019ddbd05f'),
('A43004','Ngô Hải Đăng',35,'2004-06-24','HTTT','TE3501','A43004@thanglong.edu.vn','a09e06f9f37a2119825df1d33f99f1d3e6bdd166314850dec38abf90a3b21a14'),
('A43005','Đỗ Nhật Minh',35,'2004-04-11','HTTT','TE3501','A43005@thanglong.edu.vn','7c3308d133e80f2dad7d7f715440613a1acd6fd52547e55aabf9f3770d1d5b83'),
('A43006','Dương Văn An',35,'2004-10-14','HTTT','TE3501','A43006@thanglong.edu.vn','885dd4510612c1bb751fd82cce077a1a6a7f491be78d96da95e8d1a9d960cc4b'),
('A43007','Nguyễn Hoàng Nam',35,'2004-06-30','AI','TI3501','A43007@thanglong.edu.vn','1ebdb3b9e7e7e1cb93a01ed1714bf7395a2d9122dc619f6c8545409f827ccfbc'),
('A43008','Phan Thu Trang',35,'2004-11-01','AI','TI3501','A43008@thanglong.edu.vn','ba557c51c542e132fa9a13341c6da8f9141de8e1364a4e85fb0ede78487d0f26'),
('A43009','Vũ Hải Đăng',35,'2004-11-27','AI','TI3501','A43009@thanglong.edu.vn','10accb8516a911091d47192a1944761826ee9444b9a99a1fd11dfcef91ff8d0b'),
('A43010','Trần Thị Hà',35,'2004-07-12','LGT','LG3501','A43010@thanglong.edu.vn','15232dfe8f3765c6db33baf92a109cf30d04041f61a723939dfcdca5651175ca'),
('A43011','Ngô Thị Hà',35,'2004-05-02','LGT','LG3501','A43011@thanglong.edu.vn','cd00bf3988f3975a738ce13f9bbe5ca8c5269d0debc7f2e526ca50b9fd5be76a'),
('A43012','Ngô Hoàng Nam',35,'2004-08-03','LGT','LG3501','A43012@thanglong.edu.vn','5cafc325d40c7b0afcfe652947368bea30eb24692970dc72cdbff73b7f6c8310'),
('A43013','Bùi Quỳnh Chi',35,'2004-10-11','KT','KT3501','A43013@thanglong.edu.vn','e14ab582287758b0181ac0ca7a2ce02f91894456712c8271af4029d97f401291'),
('A43014','Bùi Gia Bảo',35,'2004-07-22','KT','KT3501','A43014@thanglong.edu.vn','4ac98dd37ccccbca55f37fd7519df0d58e464db9c907e12b32576b1268170645'),
('A43015','Trần Thu Trang',35,'2004-05-10','KT','KT3501','A43015@thanglong.edu.vn','1350a46e90848fa62fe261050f0d8f8c24414c409185cf9d659df913a8021668'),
('A47110','Nguyễn Trung Hiếu',36,'2005-08-18','CNTT','TT3602','A47110@thanglong.edu.vn','4a2b72bbf58a9ec9d0bd6286a0cee47a352c81df7bf48c1b01785c52e4e3538d'),
('A47501','Đỗ Minh Châu',36,'2005-06-19','CNTT','TT3601','A47501@thanglong.edu.vn','2020fc2125e3a1ff568feab23e7ea9e2fe4fd9c17db98ab1eda61d1341b5758c'),
('A47502','Phan Minh Đức',36,'2005-05-29','CNTT','TT3601','A47502@thanglong.edu.vn','2171e03588ef0a3a0f8e306154eeea520c1430723bf9f79eaf52069a841869e3'),
('A47503','Trần Minh Châu',36,'2005-03-04','CNTT','TT3601','A47503@thanglong.edu.vn','4753a2b351bcd2ac30e8c6c138dc01e3e627e91f3e2ba086131fc08e43839549'),
('A47504','Phạm Mai Hương',36,'2005-06-02','CNTT','TT3602','A47504@thanglong.edu.vn','55feafddd3da9b8703a7986fa3c3674e24e58df970115a79e4463b3cbb0a5db1'),
('A47505','Dương Mạnh Cường',36,'2005-08-02','CNTT','TT3602','A47505@thanglong.edu.vn','0a23fb698af86dfd595660a50acb97379cf5504b4f64a8e150e0619ad312cf25'),
('A47506','Dương Thanh Lan',36,'2005-06-13','CNTT','TT3602','A47506@thanglong.edu.vn','df0629fecb1b3b0246db9199477049c00a372b5f02585faa32d2325b0537332a'),
('A47507','Bùi Thị Hà',36,'2005-01-29','HTTT','TE3601','A47507@thanglong.edu.vn','835ba544b8cd0f421ecd299bfd62f676190b3bc4e3ee1013e5a74cc1126371a6'),
('A47508','Hoàng Quốc Huy',36,'2005-02-27','HTTT','TE3601','A47508@thanglong.edu.vn','41d03642a355b311f1953d33706767a63177f17e920828dd1a2c2dd6a785b8f7'),
('A47509','Nguyễn Minh Đức',36,'2005-03-25','HTTT','TE3601','A47509@thanglong.edu.vn','93781721e0164fc2822092e5e8dffe327ea8720ddb400a9e73217fd86e3a8931'),
('A47510','Dương Việt Hoàng',36,'2005-11-13','HTTT','TE3602','A47510@thanglong.edu.vn','05518f0fc634db146e9fd44e53ce22ddf40e5eacef67969f7c9bc5d4a2647dd4'),
('A47511','Trần Nhật Minh',36,'2005-03-04','HTTT','TE3602','A47511@thanglong.edu.vn','ea6850967ebe6e2dbf4935c003377c3e889b1905c5b3babe12b67641c2df62e4'),
('A47512','Trần Quỳnh Chi',36,'2005-03-02','HTTT','TE3602','A47512@thanglong.edu.vn','9130f882e607e48fd99e2faab83d412d957068ac0a5f3456f1b59621e1ba3d8e'),
('A47513','Phạm Ngọc Anh',36,'2005-12-02','AI','TI 3601','A47513@thanglong.edu.vn','1c84f6ae4466f63f6c0fda738e5be3c70b399299d68ba2be9b63dbb775b7c34e'),
('A47514','Đặng Hồng Nhung',36,'2005-06-04','AI','TI 3601','A47514@thanglong.edu.vn','c251bb17f48c0df7d2726af8a0126ffc76780c04e37990a939a19fd0e8e647de'),
('A47515','Hoàng Quang Dũng',36,'2005-01-15','AI','TI 3601','A47515@thanglong.edu.vn','f499c163b4ecfd74ee5fb549924682c6f9fb4520ff2115e1feb93a4a5aca1313'),
('A47516','Vũ Thu Hằng',36,'2005-08-06','AI','TI 3602','A47516@thanglong.edu.vn','e5dd05e1c8a623b1be9e02f9993f68f2c0dcb8726b649adbd9ecf19b23e6c979'),
('A47517','Đặng Quốc Huy',36,'2005-10-24','AI','TI 3602','A47517@thanglong.edu.vn','81febc7b6fbe3f4da5564ffd38908ad4d582f7e9f7c9fdf60cd67c54f8c1ba7f'),
('A47518','Đặng Anh Quân',36,'2005-03-06','AI','TI 3602','A47518@thanglong.edu.vn','236ca848c8477942e3e6bffdccf39ee9c3e30e0281f2de03a8c57360d9576d42'),
('A47519','Hoàng Hải Yến',36,'2005-12-06','LGT','LG3601','A47519@thanglong.edu.vn','f494bf0d76d3c7f149d9b47cde688f8a3cfa06c051d8e190f2767c1732c07df9'),
('A47520','Phan Quang Dũng',36,'2005-04-23','LGT','LG3601','A47520@thanglong.edu.vn','67db731d6f0d8ee58779829b61f890879fce23a582c02105c2c09f8f15b6761c'),
('A47521','Bùi Mai Hương',36,'2005-03-06','LGT','LG3601','A47521@thanglong.edu.vn','da0793d7413c70ccee7687a6b4049823f60ac5d377905ede0e3c9c2695366cb7'),
('A47522','Lê Anh Quân',36,'2005-04-04','LGT','LG3602','A47522@thanglong.edu.vn','d2ca02ba1bf1f75dceb58ad646431ca569f67647c2f06f448e0483f38cbef38e'),
('A47523','Ngô Bảo Ngọc',36,'2005-10-05','LGT','LG3602','A47523@thanglong.edu.vn','9edfc3464d3a3b31b33c09be91050791bfc857d905d080531644c6ce1a4c251a'),
('A47524','Vũ Quang Dũng',36,'2005-01-15','LGT','LG3602','A47524@thanglong.edu.vn','60fbefc4c31a298ee3ef7b16fc9d777cf10beed8092b067e63fc69939787fae8'),
('A47525','Đặng Mai Hương',36,'2005-03-17','KT','KT3601','A47525@thanglong.edu.vn','7ceee6dbe5cf036622e5a959840708bc0662d8eb97d6d67848737122c562fd9b'),
('A47526','Ngô Hải Yến',36,'2005-04-27','KT','KT3601','A47526@thanglong.edu.vn','3abb2f9f1b3fbe7ac26bc2e554fcdcd4bf3f3727211ee7841a229c58c9a93f23'),
('A47527','Ngô Trung Kiên',36,'2005-01-12','KT','KT3601','A47527@thanglong.edu.vn','05610859164c54327445539c4618313064cf7003c4a5e9390564bae00dd2c2cf'),
('A47528','Đỗ Thị Hà',36,'2005-01-09','KT','KT3602','A47528@thanglong.edu.vn','b79e6118cf3e81bffaf5a961d25d06f6bfa5ec1a789e187c22179c646afb3663'),
('A47529','Trần Hải Yến',36,'2005-05-22','KT','KT3602','A47529@thanglong.edu.vn','9b4a2a1ccb4885919e24bb3c1fb7184b66b7856ec0be69cde145fc7d1246cc63'),
('A47530','Bùi Mạnh Cường',36,'2005-10-05','KT','KT3602','A47530@thanglong.edu.vn','8b5441125a9e35c2bed87db9435fc5c0f250f5e2b83b2f23b9118c5ce97b0afd'),
('A48756','Lê Đức Kiên',36,'2005-01-01','CNTT','TT3601','A48756@thanglong.edu.vn','a377bddfbe92358649b0baa4c32a38e11ad7d166e16fa23d427e53a83ca2c262'),
('A49149','Lê Thu Hiền',36,'2005-02-02','CNTT','TT3602','A49149@thanglong.edu.vn','e10506839e0b6c5e6607ad8c7a2960c9529b52d60bc0e7f268fb148e4828852c'),
('A50001','Ngô Việt Hoàng',37,'2006-10-27','CNTT','TT3701','A50001@thanglong.edu.vn','682e3701ce61b9bb2e947b064a875a4a479d45a3178d4c3e65d4859d3439802d'),
('A50002','Bùi Hoàng Nam',37,'2006-01-11','CNTT','TT3701','A50002@thanglong.edu.vn','fab10122cd11a27c6cd8ebcb03cb5995eb7054647e94e4d6699907e5f5580532'),
('A50003','Ngô Hồng Nhung',37,'2006-10-05','CNTT','TT3701','A50003@thanglong.edu.vn','31bc944194fbe6ab58a61660bd80a897c1910773ac72fb73ef540dc519283189'),
('A50004','Hoàng Diệu Linh',37,'2006-01-20','HTTT','TE3701','A50004@thanglong.edu.vn','38cef5c89e14bcb16d4f85f4c7ca9df0aca90b6027e38daef387c69542098db1'),
('A50005','Trần Khánh Linh',37,'2006-03-06','HTTT','TE3701','A50005@thanglong.edu.vn','014e2a1a67955d9836479c13256e30bf8a818cf23b55fcc8d162078268cc25b3'),
('A50006','Bùi Khánh Linh',37,'2006-09-25','HTTT','TE3701','A50006@thanglong.edu.vn','923fe7a077352619591ac1d448dbc39972f140a062841db8f29ca30dd08a0b0f'),
('A50007','Phan Quỳnh Chi',37,'2006-07-02','AI','TI3701','A50007@thanglong.edu.vn','1c968cd2b0a45fb1a656c1a75dd38e42c4a03821d514d3fe0962604ee62f87c1'),
('A50008','Trần Thành Đạt',37,'2006-08-01','AI','TI3701','A50008@thanglong.edu.vn','8acedcd196b018fc1a8778659c3cc3c1cd6d91e6129add476e58a0759c6a1b37'),
('A50009','Vũ Mai Hương',37,'2006-07-16','AI','TI3701','A50009@thanglong.edu.vn','552a871e0234d41cacebbfb92bf835ea0a683b5e25648b54bd460b6eb42a3ca7'),
('A50010','Nguyễn Anh Quân',37,'2006-12-05','LGT','LG3701','A50010@thanglong.edu.vn','bb5095c093f7389e847fe7f0022bc463032ade440fded3bd7863fef0c9e1fdfc'),
('A50011','Đặng Quang Dũng',37,'2006-10-05','LGT','LG3701','A50011@thanglong.edu.vn','fd5bd22da601d62be19956797387ccc48bee8c399bec310c8bf6f24b6ccb60e1'),
('A50012','Đặng Gia Bảo',37,'2006-12-17','LGT','LG3701','A50012@thanglong.edu.vn','4fce58ed6910c392710cb552785ccef34ea8beaeea739e2fcdd1fa9df58c3a0a'),
('A50013','Đỗ Phương Thảo',37,'2006-09-03','KT','KT3701','A50013@thanglong.edu.vn','24752d26a213d3aba6560b0ed14066fef1af5d7eeddea7064ceb83917561417a'),
('A50014','Phan Tuấn Anh',37,'2006-08-02','KT','KT3701','A50014@thanglong.edu.vn','635a079cdefddf52e8a02ac9774e4f8963bee2adf4704a6bd39db31257bf7708'),
('A50015','Phan Bảo Ngọc',37,'2006-05-16','KT','KT3701','A50015@thanglong.edu.vn','79ea1683eefad75a94c4ef7fd1d794078e72208dda74ef6219e77b52cff9cf19');

DROP TABLE IF EXISTS `tai_khoan`;
CREATE TABLE `tai_khoan` (
  `id` int NOT NULL AUTO_INCREMENT,
  `ma_gv` varchar(20) NOT NULL,
  `ho_ten` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `mat_khau` varchar(64) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`),
  UNIQUE KEY `ma_gv` (`ma_gv`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `tai_khoan` VALUES
(3,'A47110','Nguyen Trung Hieu','A47110@thanglong.edu.vn','8ce131c0eddeed83badcf3562e49326cdba2896d8f16169105d39ef9d7572fbc'),
(4,'A46909','Le Kien','A46909@thanglong.edu.vn','a377bddfbe92358649b0baa4c32a38e11ad7d166e16fa23d427e53a83ca2c262');

DROP TABLE IF EXISTS `dang_ky`;
CREATE TABLE `dang_ky` (
  `id` int NOT NULL AUTO_INCREMENT,
  `ma_sv` varchar(15) NOT NULL,
  `ma_lhp` varchar(15) NOT NULL,
  `ma_hp` varchar(10) NOT NULL,
  `thoi_gian_dk` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `diem_gk` decimal(4,2) DEFAULT NULL,
  `diem_ck` decimal(4,2) DEFAULT NULL,
  `diem_tong_ket` decimal(4,2) GENERATED ALWAYS AS (round((case when ((`diem_gk` >= 7) and (`diem_ck` >= `diem_gk`)) then `diem_ck` else ((`diem_gk` * 0.4) + (`diem_ck` * 0.6)) end),2)) STORED,
  `nguoi_cap_nhat` varchar(10) DEFAULT NULL,
  `ngay_cap_nhat` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ma_sv` (`ma_sv`,`ma_hp`),
  KEY `ma_lhp` (`ma_lhp`,`ma_hp`),
  KEY `nguoi_cap_nhat` (`nguoi_cap_nhat`),
  CONSTRAINT `dang_ky_ibfk_1` FOREIGN KEY (`ma_sv`) REFERENCES `sinh_vien` (`ma_sv`),
  CONSTRAINT `dang_ky_ibfk_2` FOREIGN KEY (`ma_lhp`, `ma_hp`) REFERENCES `lop_hoc_phan` (`ma_lhp`, `ma_hp`),
  CONSTRAINT `dang_ky_ibfk_3` FOREIGN KEY (`nguoi_cap_nhat`) REFERENCES `tai_khoan` (`ma_gv`) ON DELETE SET NULL,
  CONSTRAINT `dang_ky_chk_2` CHECK ((`diem_gk` between 0 and 10)),
  CONSTRAINT `dang_ky_chk_3` CHECK ((`diem_ck` between 0 and 10))
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `dang_ky` (`id`, `ma_sv`, `ma_lhp`, `ma_hp`, `thoi_gian_dk`, `diem_gk`, `diem_ck`, `nguoi_cap_nhat`, `ngay_cap_nhat`) VALUES
(3,'A47110','261CS22301','CS223','2026-12-12 23:00:00',10.00,9.00,'A46909','2026-12-14 01:47:15'),
(9,'A48756','261CS22301','CS223','2026-12-17 01:00:27',8.00,8.50,'A47110','2026-12-17 01:00:27'),
(10,'A48756','261CS21001','CS210','2026-12-17 01:00:27',7.50,7.00,'A47110','2026-12-17 01:00:27'),
(11,'A48756','261CS22401','CS224','2026-12-17 01:00:27',8.50,9.00,'A47110','2026-12-17 01:00:27'),
(12,'A48756','261CS32001','CS320','2026-12-17 01:00:27',6.50,7.00,'A47110','2026-12-17 01:00:27'),
(13,'A48756','261GE23203','GE232','2026-12-17 01:00:27',7.00,8.00,'A47110','2026-12-17 01:00:28'),
(14,'A49149','261CS22302','CS223','2026-12-17 01:00:27',9.00,9.00,'A47110','2026-12-17 01:00:28'),
(15,'A49149','261CS12102','CS121','2026-12-17 01:00:27',7.00,7.50,'A47110','2026-12-17 01:00:28'),
(16,'A49149','261CS31002','CS310','2026-12-17 01:00:27',8.00,7.50,'A47110','2026-12-17 01:00:28'),
(17,'A49149','261CS33001','CS330','2026-12-17 01:00:27',8.50,8.50,'A47110','2026-12-17 01:00:28'),
(18,'A49149','261GE23204','GE232','2026-12-17 01:00:27',9.00,9.50,'A47110','2026-12-17 01:00:28'),
(19,'A47110','261CS21002','CS210','2026-12-17 01:00:44',8.50,9.00,'A47110','2026-12-17 01:00:44'),
(20,'A47110','261CS12101','CS121','2026-12-17 01:00:44',8.00,8.50,'A47110','2026-12-17 01:04:10'),
(21,'A47110','261CS22402','CS224','2026-12-17 01:00:44',9.00,9.00,'A47110','2026-12-17 01:00:44'),
(22,'A47110','261CS31002','CS310','2026-12-17 01:00:44',7.50,8.00,'A47110','2026-12-17 01:00:44'),
(23,'A47110','261GE23203','GE232','2026-12-17 01:00:44',8.00,8.50,'A47110','2026-12-17 01:00:44');

SET FOREIGN_KEY_CHECKS = 1;

-- View quy đổi điểm tổng kết sang hệ 4
CREATE OR REPLACE VIEW `v_diem_he4` AS
select `dk`.`id` AS `id`,`dk`.`ma_sv` AS `ma_sv`,`dk`.`ma_hp` AS `ma_hp`,`hp`.`so_tin_chi` AS `so_tin_chi`,`dk`.`diem_tong_ket` AS `diem_tong_ket`,
  (case
    when (`dk`.`diem_tong_ket` >= 8.5) then 4.0
    when (`dk`.`diem_tong_ket` >= 8.0) then 3.5
    when (`dk`.`diem_tong_ket` >= 7.0) then 3.0
    when (`dk`.`diem_tong_ket` >= 6.5) then 2.5
    when (`dk`.`diem_tong_ket` >= 5.5) then 2.0
    when (`dk`.`diem_tong_ket` >= 5.0) then 1.5
    when (`dk`.`diem_tong_ket` >= 4.0) then 1.0
    else 0.0 end) AS `diem_he4`
from (`dang_ky` `dk` join `hoc_phan` `hp` on((`hp`.`ma_hp` = `dk`.`ma_hp`)))
where (`dk`.`diem_tong_ket` is not null);
