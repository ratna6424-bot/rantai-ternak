package com.example.data

import com.example.model.DifficultyLevel
import com.example.model.QuizQuestion
import com.example.model.ReflectionPrompt

object QuizAndEvalData {

    // 15 Soal Kuis Interaktif
    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            chapterRef = 1,
            difficulty = DifficultyLevel.MUDAH,
            question = "Apa yang dimaksud dengan rantai pasok (supply chain) agribisnis ternak?",
            options = listOf(
                "Kegiatan menyembelih hewan ternak di pasar tradisional",
                "Jaringan terpadu aliran produk, informasi, dan keuangan dari penyedia input hingga konsumen akhir",
                "Proses mencampur pakan konsentrat di gudang peternak",
                "Daftar harga daging di supermarket kota besar"
            ),
            correctIndex = 1,
            explanation = "Rantai pasok agribisnis ternak mencakup keseluruhan alur dari penyediaan input produksi (hulu), budidaya, pengolahan, hingga distribusi ke konsumen akhir (hilir)."
        ),
        QuizQuestion(
            id = "q2",
            chapterRef = 1,
            difficulty = DifficultyLevel.MUDAH,
            question = "Subsistem yang bertugas menyediakan bibit, pakan, vitamin, dan peralatan kandang disebut subsistem...",
            options = listOf(
                "Agribisnis hilir",
                "Agribisnis jasa konsumen",
                "Agribisnis hulu",
                "Agribisnis pemasaran ritel"
            ),
            correctIndex = 2,
            explanation = "Agribisnis hulu adalah bagian awal yang menyediakan sarana produksi (input) bagi peternak sebelum budidaya berlangsung."
        ),
        QuizQuestion(
            id = "q3",
            chapterRef = 2,
            difficulty = DifficultyLevel.MUDAH,
            question = "Komponen biaya terbesar dalam pemeliharaan ternak intensif umumnya berasal dari...",
            options = listOf(
                "Peralatan timbangan",
                "Biaya listrik lampu kandang",
                "Biaya pakan ternak (60%–75%)",
                "Biaya cetak label kemasan"
            ),
            correctIndex = 2,
            explanation = "Pakan menyumbang 60% hingga 75% dari total biaya produksi ternak, sehingga manajemen efisiensi pakan sangat menentukan keuntungan."
        ),
        QuizQuestion(
            id = "q4",
            chapterRef = 2,
            difficulty = DifficultyLevel.SEDANG,
            question = "Manakah ciri fisik DOC (Day Old Chick) berkualitas baik saat diterima di kandang?",
            options = listOf(
                "Bulu lengket, kaki dingin, dan suara lemah",
                "Gerakan lincah, mata cerah, pusar kering tertutup rapat, bobot seragam",
                "Perut membengkak dan posisi tubuh condong ke belakang",
                "Bobot di bawah 25 gram dan sangat heterogen"
            ),
            correctIndex = 1,
            explanation = "DOC unggul memiliki bobot seragam (±37–42 g), mata jernih, pusar kering dan menutup baik, serta aktif bergerak."
        ),
        QuizQuestion(
            id = "q5",
            chapterRef = 3,
            difficulty = DifficultyLevel.SEDANG,
            question = "Apa fungsi masa istirahat kandang (kosong kandang) minimal 14 hari sebelum ternak baru masuk?",
            options = listOf(
                "Menghemat gaji pekerja sepanjang tahun",
                "Memutus siklus hidup bibit penyakit dari periode pemeliharaan sebelumnya",
                "Membuat kandang terlihat lebih tua",
                "Menambah jumlah lalat di sekitar kandang"
            ),
            correctIndex = 1,
            explanation = "Setelah pembersihan dan disinfeksi, kandang diistirahatkan agar sisa patogen mati sehingga bibit baru aman dari penularan penyakit."
        ),
        QuizQuestion(
            id = "q6",
            chapterRef = 3,
            difficulty = DifficultyLevel.SEDANG,
            question = "Peternak ayam broiler mencatat total pakan habis 3.000 kg dan total bobot ayam dipanen 2.000 kg. Berapakah nilai FCR-nya?",
            options = listOf(
                "0,67",
                "1,50",
                "2,00",
                "1,00"
            ),
            correctIndex = 1,
            explanation = "Rumus FCR = Total Pakan (3.000 kg) / Total Bobot Panen (2.000 kg) = 1,50."
        ),
        QuizQuestion(
            id = "q7",
            chapterRef = 4,
            difficulty = DifficultyLevel.MUDAH,
            question = "Produk pangan asal hewan di Indonesia harus memenuhi standar ASUH, yaitu...",
            options = listOf(
                "Asli, Segar, Utuh, Hemat",
                "Aman, Sehat, Utuh, Halal",
                "Alami, Stabil, Unggul, Higienis",
                "Aman, Cepat, Unik, Halal"
            ),
            correctIndex = 1,
            explanation = "ASUH adalah standar baku mutu produk ternak: Aman, Sehat, Utuh, dan Halal."
        ),
        QuizQuestion(
            id = "q8",
            chapterRef = 4,
            difficulty = DifficultyLevel.SEDANG,
            question = "Mengapa susu segar setelah diperah harus segera didinginkan pada suhu ≤4°C?",
            options = listOf(
                "Agar susu membeku menjadi es batu",
                "Untuk menghambat pertumbuhan bakteri pembusuk yang cepat berkembang di suhu ruang",
                "Supaya warna susu berubah menjadi kuning",
                "Agar lemak susu hilang seluruhnya"
            ),
            correctIndex = 1,
            explanation = "Susu adalah media tumbuh bakteri yang sangat baik; pendinginan cepat ≤4°C memperlambat perkembangbiakan mikroorganisme."
        ),
        QuizQuestion(
            id = "q9",
            chapterRef = 4,
            difficulty = DifficultyLevel.SEDANG,
            question = "Sertifikat Nomor Kontrol Veteriner (NKV) pada unit usaha pengolahan daging atau RPH menandakan bahwa...",
            options = listOf(
                "Usaha tersebut bebas pajak selamanya",
                "Unit usaha telah memenuhi persyaratan higiene dan sanitasi keamanan pangan asal hewan",
                "Produk hanya boleh dijual di luar negeri",
                "Daging tidak perlu dikemas saat dijual"
            ),
            correctIndex = 1,
            explanation = "NKV adalah bukti tertulis sah bahwa unit usaha produk hewan telah memenuhi standar higiene-sanitasi pemerintah."
        ),
        QuizQuestion(
            id = "q10",
            chapterRef = 5,
            difficulty = DifficultyLevel.MUDAH,
            question = "Suhu ideal penyimpanan produk daging beku (frozen meat) dalam sistem rantai dingin adalah...",
            options = listOf(
                "25°C hingga 30°C",
                "10°C hingga 15°C",
                "0°C hingga 4°C",
                "-18°C atau lebih rendah"
            ),
            correctIndex = 3,
            explanation = "Produk daging segar dingin (chilled) dijaga di 0–4°C, sedangkan daging beku (frozen) wajib dijaga pada suhu ≤ -18°C."
        ),
        QuizQuestion(
            id = "q11",
            chapterRef = 5,
            difficulty = DifficultyLevel.SEDANG,
            question = "Keuntungan utama saluran distribusi pendek atau langsung bagi peternak adalah...",
            options = listOf(
                "Produk melewati lebih banyak tengkulak",
                "Margin keuntungan peternak lebih baik dan produk lebih cepat sampai dalam kondisi segar",
                "Waktu pengiriman menjadi jauh lebih lambat",
                "Peternak tidak perlu menjaga mutu produk"
            ),
            correctIndex = 1,
            explanation = "Saluran distribusi yang ringkas mengurangi biaya perantara dan mempercepat produk tiba di konsumen dalam kondisi segar."
        ),
        QuizQuestion(
            id = "q12",
            chapterRef = 5,
            difficulty = DifficultyLevel.SULIT,
            question = "Apa risiko terbesar jika rantai dingin (cold chain) terputus selama 4 jam pada saat bongkar muat daging ayam segar?",
            options = listOf(
                "Daging bertambah berat dan makin awet",
                "Suhu daging naik ke zona bahaya sehingga bakteri berkembang cepat dan daging cepat busuk",
                "Kemasan vakum otomatis mengeras",
                "Nilai gizi protein meningkat dua kali lipat"
            ),
            correctIndex = 1,
            explanation = "Fluktuasi suhu di atas 5°C (temperature danger zone) memicu pertumbuhan bakteri patogen dan pembusuk secara eksponensial."
        ),
        QuizQuestion(
            id = "q13",
            chapterRef = 6,
            difficulty = DifficultyLevel.SEDANG,
            question = "Penerapan metode FIFO (First In First Out) di gudang pakan maupun ritel telur bertujuan untuk...",
            options = listOf(
                "Menjual barang yang paling baru datang terlebih dahulu",
                "Memastikan stok yang lebih dulu masuk dikeluarkan lebih awal agar tidak kedaluwarsa",
                "Menumpuk barang lama di bagian paling belakang selamanya",
                "Menghapus pencatatan tanggal masuk barang"
            ),
            correctIndex = 1,
            explanation = "FIFO mencegah penumpukan stok lama sehingga kualitas pakan maupun kesegaran telur/daging tetap terjaga."
        ),
        QuizQuestion(
            id = "q14",
            chapterRef = 6,
            difficulty = DifficultyLevel.SULIT,
            question = "Sebuah kelompok peternak sapi mengolah kotoran ternak menjadi pupuk kompos untuk dijual ke petani jagung pemasok hijauan mereka. Konsep ini disebut...",
            options = listOf(
                "Rantai pasok satu arah boros biaya",
                "Ekonomi sirkular terintegrasi dalam agribisnis berkelanjutan",
                "Distribusi panjang tanpa pencatatan",
                "Monopoli pasar daging"
            ),
            correctIndex = 1,
            explanation = "Ekonomi sirkular memanfaatkan limbah peternakan menjadi input pertanian (kompos) yang kembali mendukung ketersediaan pakan ternak."
        ),
        QuizQuestion(
            id = "q15",
            chapterRef = 6,
            difficulty = DifficultyLevel.SULIT,
            question = "Jika suatu peternakan ingin menekan biaya produksi tanpa mengorbankan kualitas karkas, keputusan rantai pasok manakah yang paling tepat?",
            options = listOf(
                "Membeli DOC murah yang tidak bersertifikat kesehatan",
                "Mengurangi ventilasi kandang dan air minum",
                "Membentuk koperasi pembelian pakan kolektif dan memperketat recording FCR di kandang",
                "Menghentikan vaksinasi rutin ternak"
            ),
            correctIndex = 2,
            explanation = "Pembelian pakan kolektif menurunkan harga beli per kg secara legal, sementara kontrol FCR meminimalkan pakan terbuang tanpa mengorbankan kesehatan ternak."
        )
    )

    // 20 Soal Evaluasi Akhir: Mudah 30% (6), Sedang 40% (8), Sulit 30% (6)
    val evaluationQuestions: List<QuizQuestion> = listOf(
        // 6 Soal Mudah (30%)
        QuizQuestion(
            id = "e1",
            chapterRef = 1,
            difficulty = DifficultyLevel.MUDAH,
            question = "Urutan alur umum rantai pasok agribisnis ternak dari awal hingga akhir adalah...",
            options = listOf(
                "Konsumen -> Pengecer -> Kandang -> Pemasok pakan",
                "Input produksi -> Budidaya ternak -> Pengolahan -> Distribusi -> Konsumen akhir",
                "Pengolahan -> Input produksi -> Konsumen -> Budidaya",
                "Distribusi -> Pengolahan -> Input -> Konsumen"
            ),
            correctIndex = 1,
            explanation = "Alur rantai pasok selalu bergerak dari penyediaan input (hulu), proses budidaya, panen & pengolahan, distribusi, hingga konsumen akhir (hilir)."
        ),
        QuizQuestion(
            id = "e2",
            chapterRef = 2,
            difficulty = DifficultyLevel.MUDAH,
            question = "Manakah kelompok yang seluruhnya termasuk input produksi peternakan?",
            options = listOf(
                "Bakso sapi, keju mozzarella, brosur iklan",
                "DOC ayam, pakan konsentrat, vaksin, dan tempat minum otomatis",
                "Mobil boks berpendingin, kasir supermarket, dan struk belanja",
                "Daging fillet, telur asin, dan susu UHT"
            ),
            correctIndex = 1,
            explanation = "DOC, pakan, vaksin, dan peralatan kandang merupakan sarana produksi (input) di subsistem hulu."
        ),
        QuizQuestion(
            id = "e3",
            chapterRef = 3,
            difficulty = DifficultyLevel.MUDAH,
            question = "Kegiatan mencatat jumlah pakan, bobot ternak, dan angka kematian setiap hari di kandang disebut...",
            options = listOf(
                "Grading",
                "Recording",
                "Packing",
                "Retailing"
            ),
            correctIndex = 1,
            explanation = "Recording adalah pencatatan rutin seluruh data teknis dan ekonomis selama pemeliharaan ternak."
        ),
        QuizQuestion(
            id = "e4",
            chapterRef = 4,
            difficulty = DifficultyLevel.MUDAH,
            question = "Contoh produk hasil pengolahan susu yang memiliki nilai tambah lebih tinggi adalah...",
            options = listOf(
                "Jerami kering",
                "Yogurt dan susu pasteurisasi kemasan higienis",
                "Pakan starter unggas",
                "Kotoran ternak mentah"
            ),
            correctIndex = 1,
            explanation = "Mengolah susu segar menjadi yogurt atau susu pasteurisasi memperpanjang masa simpan dan meningkatkan nilai jual."
        ),
        QuizQuestion(
            id = "e5",
            chapterRef = 5,
            difficulty = DifficultyLevel.MUDAH,
            question = "Pelaku yang membeli produk dalam jumlah besar dari produsen/pengolah lalu menyalurkannya ke toko-toko pengecer disebut...",
            options = listOf(
                "Konsumen akhir",
                "Pedagang besar / distributor",
                "Pemasok bibit DOC",
                "Dokter hewan RPH"
            ),
            correctIndex = 1,
            explanation = "Pedagang besar/distributor menampung barang dalam volume besar untuk disalurkan ke jaringan pengecer."
        ),
        QuizQuestion(
            id = "e6",
            chapterRef = 6,
            difficulty = DifficultyLevel.MUDAH,
            question = "Tujuan utama efisiensi rantai pasok dalam usaha agribisnis ternak adalah...",
            options = listOf(
                "Memperpanjang jarak pengiriman agar ongkos naik",
                "Menghasilkan produk bermutu tinggi dengan biaya, waktu, dan susut hasil seminimal mungkin",
                "Membuat konsumen sulit mendapatkan daging",
                "Menghilangkan pencatatan keuangan"
            ),
            correctIndex = 1,
            explanation = "Efisiensi rantai pasok mengoptimalkan biaya, waktu tempuh, mutu produk, dan menekan tingkat kerusakan/susut."
        ),

        // 8 Soal Sedang (40%)
        QuizQuestion(
            id = "e7",
            chapterRef = 1,
            difficulty = DifficultyLevel.SEDANG,
            question = "Jika permintaan konsumen terhadap daging ayam fillet rendah lemak meningkat di perkotaan, informasi ini harus segera mengalir ke hulu agar...",
            options = listOf(
                "Peternak menghentikan seluruh kegiatan kandang",
                "Pengolah dan peternak dapat menyesuaikan ukuran panen, proses pemotongan, dan pengemasan sesuai permintaan pasar",
                "Harga pakan dinaikkan tanpa alasan",
                "Pengecer menutup lemari pendingin"
            ),
            correctIndex = 1,
            explanation = "Aliran informasi dari hilir ke hulu membantu produsen menyesuaikan jenis dan mutu produk sesuai selera pasar."
        ),
        QuizQuestion(
            id = "e8",
            chapterRef = 2,
            difficulty = DifficultyLevel.SEDANG,
            question = "Mengapa pemberian pakan pada ayam pedaging dibedakan menjadi fase starter dan fase finisher?",
            options = listOf(
                "Karena warna kemasan karung harus berbeda",
                "Kebutuhan protein dan energi ayam berubah sesuai fase pertumbuhan umur",
                "Supaya ayam tidak mengenal rasa pakan",
                "Agar biaya pakan menjadi dua kali lebih mahal"
            ),
            correctIndex = 1,
            explanation = "Fase starter membutuhkan protein tinggi untuk pembentukan organ dan jaringan awal, sedangkan fase finisher membutuhkan energi tinggi untuk pembentukan bobot."
        ),
        QuizQuestion(
            id = "e9",
            chapterRef = 3,
            difficulty = DifficultyLevel.SEDANG,
            question = "Sebuah kandang ayam berkapasitas 2.000 ekor mencatat kematian 40 ekor selama satu siklus. Berapakah persentase mortalitasnya?",
            options = listOf(
                "0,5%",
                "2,0%",
                "4,0%",
                "20,0%"
            ),
            correctIndex = 1,
            explanation = "Mortalitas = (40 / 2.000) x 100% = 2,0%, yang masih tergolong baik (< 3–4%)."
        ),
        QuizQuestion(
            id = "e10",
            chapterRef = 3,
            difficulty = DifficultyLevel.SEDANG,
            question = "Tindakan tepat saat memanen ayam pedaging agar tidak terjadi memar pada daging karkas adalah...",
            options = listOf(
                "Menangkap ayam sambil dikejar pada siang terik",
                "Memadamkan/meredupkan cahaya, menangkap tenang pada bagian kaki dengan lembut, dan memanen saat suhu sejuk",
                "Memasukkan ayam sebanyak mungkin ke dalam satu keranjang sempit",
                "Memberi makan berlebihan tepat 5 menit sebelum masuk keranjang"
            ),
            correctIndex = 1,
            explanation = "Penangkapan tenang di suhu sejuk dengan cahaya redup mengurangi kepanikan ayam sehingga karkas bebas memar."
        ),
        QuizQuestion(
            id = "e11",
            chapterRef = 4,
            difficulty = DifficultyLevel.SEDANG,
            question = "Mengapa pencucian telur konsumsi dengan air dingin tidak disarankan secara sembarangan tanpa sanitasi khusus?",
            options = listOf(
                "Membuat cangkang telur menjadi sangat keras",
                "Dapat merusak lapisan kutikula pelindung sehingga pori-pori terbuka dan bakteri mudah masuk ke dalam telur",
                "Mengubah kuning telur menjadi putih",
                "Menghilangkan seluruh kandungan kalsium cangkang"
            ),
            correctIndex = 1,
            explanation = "Lapisan kutikula alami melindungi pori-pori kerabang dari masuknya bakteri; pencucian yang salah membuat telur lebih cepat busuk."
        ),
        QuizQuestion(
            id = "e12",
            chapterRef = 5,
            difficulty = DifficultyLevel.SEDANG,
            question = "Seorang peternak kambing di Bone bekerja sama langsung dengan pemilik restoran sate lokal untuk memasok 15 ekor kambing sehat per bulan. Bentuk saluran distribusi ini termasuk...",
            options = listOf(
                "Saluran sangat panjang melalui 4 perantara",
                "Kemitraan pasok langsung B2B (Business-to-Business) tanpa perantara berlapis",
                "Sistem lelang pasar hewan tradisional",
                "Penjualan insidental saat hari raya saja"
            ),
            correctIndex = 1,
            explanation = "Pasokan terjadwal langsung dari peternak ke restoran (HOREKA) memotong rantai perantara dan menjaga kestabilan pendapatan."
        ),
        QuizQuestion(
            id = "e13",
            chapterRef = 6,
            difficulty = DifficultyLevel.SEDANG,
            question = "Mengapa penggunaan timbangan sapi resmi saat transaksi jual beli di tingkat peternak meningkatkan efisiensi rantai pasok?",
            options = listOf(
                "Membuat sapi menjadi lebih berat",
                "Menciptakan transparansi harga berbasis bobot nyata dan mempermudah analisis keuntungan",
                "Menghilangkan kebutuhan pakan di kandang",
                "Menambah jumlah perantara di pasar hewan"
            ),
            correctIndex = 1,
            explanation = "Penimbangan akurat menghilangkan selisih tafsiran yang merugikan dan menyediakan data evaluasi usaha yang valid."
        ),
        QuizQuestion(
            id = "e14",
            chapterRef = 6,
            difficulty = DifficultyLevel.SEDANG,
            question = "Keterlambatan pembayaran dari pedagang pengepul kepada peternak paling berdampak pada...",
            options = listOf(
                "Aliran keuangan terganggu sehingga peternak kesulitan membeli DOC dan pakan siklus berikutnya",
                "Kualitas susu di pabrik otomatis membaik",
                "Harga jagung dunia langsung turun",
                "Jumlah konsumen di pasar bertambah"
            ),
            correctIndex = 0,
            explanation = "Gangguan pada aliran keuangan menghambat modal kerja peternak untuk memulai kembali siklus penyediaan input produksi."
        ),

        // 6 Soal Sulit (30%)
        QuizQuestion(
            id = "e15",
            chapterRef = 2,
            difficulty = DifficultyLevel.SULIT,
            question = "Seorang peternak membeli pakan harga murah Rp500/kg lebih rendah dari standar, tetapi menyebabkan FCR naik dari 1,45 menjadi 1,85 dan masa panen mundur 6 hari. Analisis terbaik atas kasus ini adalah...",
            options = listOf(
                "Peternak tetap untung besar karena harga per karung pakan lebih murah",
                "Pembelian pakan murah tersebut justru tidak efisien karena total biaya pakan per kg daging dan risiko kematian selama 6 hari tambahan meningkat tajam",
                "FCR tidak berhubungan dengan biaya usaha peternakan",
                "Keterlambatan panen selama 6 hari selalu menurunkan konsumsi pakan"
            ),
            correctIndex = 1,
            explanation = "Efisiensi pakan diukur dari biaya pakan per kg pertambahan bobot (cost per kg gain), bukan sekadar harga pakan per kg."
        ),
        QuizQuestion(
            id = "e16",
            chapterRef = 3,
            difficulty = DifficultyLevel.SULIT,
            question = "Jika suhu kandang broiler fase finisher terlalu panas (34°C) tanpa kipas/ventilasi memadai, dampak berantai terhadap rantai pasok adalah...",
            options = listOf(
                "Nafsu makan naik drastis dan panen dipercepat",
                "Ayam mengalami heat stress, konsumsi pakan turun, bobot tidak capai target, risiko kematian meningkat, sehingga pasokan ke RPA tidak memenuhi kontrak",
                "Kualitas daging otomatis memenuhi standar ekspor",
                "FCR turun menjadi 1,0"
            ),
            correctIndex = 1,
            explanation = "Heat stress di tahap produksi langsung mengganggu target bobot panen, merusak kuantitas pasokan ke tahap pengolahan/pasar, dan memicu kerugian finansial."
        ),
        QuizQuestion(
            id = "e17",
            chapterRef = 4,
            difficulty = DifficultyLevel.SULIT,
            question = "Suatu UMKM olahan daging sapi mengalami komplain pelanggan karena sosis berlendir setelah 3 hari meski disimpan di lemari es. Titik kritis rantai pasok yang paling perlu diaudit pertama kali adalah...",
            options = listOf(
                "Warna brosur promosi di media sosial",
                "Higiene alat giling, suhu rantai dingin saat bahan baku diterima, dan proses pemasakan/pengemasan vakum",
                "Jenis pagar di sekitar kandang sapi",
                "Jarak rumah pemilik toko dari jalan raya"
            ),
            correctIndex = 1,
            explanation = "Daging berlendir dalam waktu singkat merupakan indikator kontaminasi bakteri akibat sanitasi proses atau putusnya cold chain pada bahan baku."
        ),
        QuizQuestion(
            id = "e18",
            chapterRef = 5,
            difficulty = DifficultyLevel.SULIT,
            question = "Peternakan telur berkapasitas 10.000 butir/hari kehilangan 5% telur retak akibat kemasan buruk, dengan harga jual telur utuh Rp2.000/butir dan telur retak Rp1.000/butir. Jika menggunakan egg tray standar susut turun ke 1% dengan tambahan biaya kemasan Rp150.000/hari. Manakah keputusan yang lebih efisien?",
            options = listOf(
                "Tetap memakai kemasan lama karena tidak perlu keluar uang Rp150.000",
                "Beralih ke egg tray standar karena menyelamatkan 400 butir x selisih Rp1.000 = Rp400.000/hari, sehingga masih hemat bersih Rp250.000/hari",
                "Menghentikan pengiriman telur sepenuhnya",
                "Menjual seluruh telur dalam keadaan retak"
            ),
            correctIndex = 1,
            explanation = "Pengurangan susut dari 5% (500 butir) ke 1% (100 butir) menyelamatkan 400 butir dengan selisih nilai Rp400.000/hari—jauh melampaui biaya kemasan Rp150.000/hari."
        ),
        QuizQuestion(
            id = "e19",
            chapterRef = 6,
            difficulty = DifficultyLevel.SULIT,
            question = "Dalam merancang rantai pasok peternakan sapi potong terpadu di SMK, manakah kombinasi strategi yang paling menjaga keseimbangan biaya, mutu, dan keberlanjutan?",
            options = listOf(
                "Membeli pakan eceran harian, tanpa recording, menjual lewat 4 perantara",
                "Memanfaatkan hijauan bank pakan + limbah pertanian lokal, mencatat ADG rutin, bermitra RPH Halal-NKV, mengolah feses jadi kompos, dan menjual langsung ke pasar/HOREKA",
                "Memadatkan kandang melebihi kapasitas untuk menghemat atap",
                "Mengirim daging tanpa pendingin agar ongkos truk murah"
            ),
            correctIndex = 1,
            explanation = "Integrasi bank pakan lokal, recording terukur, kemitraan RPH tersertifikasi, ekonomi sirkular limbah, dan saluran pemasaran ringkas menciptakan efisiensi menyeluruh."
        ),
        QuizQuestion(
            id = "e20",
            chapterRef = 1,
            difficulty = DifficultyLevel.SULIT,
            question = "Mengapa kegagalan manajemen di satu titik rantai pasok (misalnya wabah penyakit di tingkat budidaya) dapat mengguncang harga hingga tingkat konsumen akhir?",
            options = listOf(
                "Karena setiap pelaku rantai pasok saling terhubung; penurunan pasokan ternak sehat mengurangi volume ke RPH dan pasar sehingga kelangkaan memicu lonjakan harga",
                "Karena konsumen tidak pernah peduli pada ketersediaan daging",
                "Karena pabrik pakan langsung berubah menjadi toko baju",
                "Karena transaksi keuangan berhenti hanya di bank"
            ),
            correctIndex = 0,
            explanation = "Sifat rantai pasok yang saling bergantung membuat gangguan pasokan di hulu/on-farm berdampak langsung pada pasokan hilir, stabilitas harga, dan kepercayaan pasar."
        )
    )

    val reflectionPrompts: List<ReflectionPrompt> = listOf(
        ReflectionPrompt(
            id = "ref_1",
            question = "1. Menurutmu, bagian mana dari rantai pasok agribisnis ternak (input, budidaya, pengolahan, atau distribusi) yang paling menentukan keberhasilan usaha peternakan? Jelaskan alasanmu!",
            hint = "Tuliskan pendapatmu berdasarkan materi Bab 1–6 dan hasil simulasi..."
        ),
        ReflectionPrompt(
            id = "ref_2",
            question = "2. Jika kelak kamu mengelola usaha peternakan di daerahmu (seperti ayam pedaging, sapi potong, atau kambing), strategi efisiensi apa yang akan kamu terapkan?",
            hint = "Contoh: pembelian pakan kolektif, biosekuriti ketat, pemasaran langsung..."
        ),
        ReflectionPrompt(
            id = "ref_3",
            question = "3. Hal baru apa yang paling berkesan setelah mempelajari peta konsep, studi kasus, dan simulasi RANTAI TERNAK?",
            hint = "Tuliskan pemahaman barumu tentang alur hulu hingga hilir..."
        )
    )
}
