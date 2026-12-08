package com.example.data

import com.example.R
import com.example.model.CaseAnalysisQuestion
import com.example.model.CaseStudy
import com.example.model.SupplyChainStage
import com.example.model.VideoResource

object ConceptMapAndCasesData {

    val mainLearningGoal = "Murid mampu memahami, menganalisis, dan menjelaskan alur rantai pasok (supply chain) agribisnis ternak mulai dari penyediaan input produksi, proses produksi, hingga distribusi produk ternak sampai ke konsumen akhir, sebagai dasar pengelolaan usaha agribisnis ternak yang efisien."

    val learningIndicators: List<String> = listOf(
        "Mengidentifikasi pengertian rantai pasok agribisnis ternak.",
        "Mengidentifikasi komponen penyediaan input produksi ternak.",
        "Menjelaskan tahapan proses produksi ternak di kandang.",
        "Menjelaskan pengolahan hasil ternak dan prinsip ASUH.",
        "Mengidentifikasi pelaku distribusi dan saluran pemasaran.",
        "Menganalisis hubungan timbal balik antarbagian rantai pasok.",
        "Menjelaskan cara meningkatkan efisiensi rantai pasok peternakan."
    )

    val userGuideSteps: List<Pair<String, String>> = listOf(
        "1. Bebas Akses Tanpa Login" to "Seluruh materi, peta konsep, simulasi, kuis, evaluasi, dan sertifikat terbuka gratis bagi semua pengguna tanpa perlu akun atau kata sandi.",
        "2. Pelajari 6 Bab Materi" to "Buka menu Materi untuk membaca Bab 1 hingga Bab 6 secara berurutan. Jawab pertanyaan latihan di akhir bab untuk menandai bab selesai.",
        "3. Eksplorasi Peta Konsep & Video" to "Ketuk tiap simpul pada Peta Konsep Interaktif untuk melihat detail pelaku, tantangan, dan solusi. Putar Video Pembelajaran untuk memperkaya pemahaman visual.",
        "4. Uji Strategi di Simulasi & Studi Kasus" to "Jalankan Simulasi Usaha Ayam Pedaging dan pecahkan 3 Studi Kasus nyata untuk melatih kemampuan analisis rantai pasok.",
        "5. Kerjakan Kuis, Evaluasi & Refleksi" to "Uji kemampuan dengan 15 soal Kuis Interaktif dan 20 soal Evaluasi Akhir, lalu tulis refleksi belajarmu.",
        "6. Cetak Sertifikat & Bagikan" to "Setelah menyelesaikan materi dan evaluasi, isi namamu secara sukarela di menu Sertifikat untuk menyimpan atau mencetak bukti penyelesaian dalam format PDF."
    )

    val supplyChainStages: List<SupplyChainStage> = listOf(
        SupplyChainStage(
            stepNumber = 1,
            title = "Penyediaan Input Produksi",
            shortTag = "Hulu (Input)",
            definition = "Tahap awal penyediaan seluruh sarana dan bahan yang dibutuhkan sebelum proses pemeliharaan ternak dimulai.",
            activities = listOf(
                "Pengadaan bibit unggul (DOC, DOD, bakalan sapi/kambing).",
                "Produksi dan pengadaan pakan konsentrat serta hijauan.",
                "Penyediaan vaksin, obat hewan, vitamin, dan peralatan kandang."
            ),
            actors = listOf("Perusahaan pembibitan (Breeding Farm)", "Pabrik pakan & toko sapronak", "Pemasok obat hewan & koperasi peternak"),
            example = "Peternak memesan 1.000 ekor DOC broiler grade A dan 3 ton pakan starter dari koperasi mitra.",
            output = "Bibit sehat, pakan bergizi seimbang, dan sarana kandang siap pakai.",
            challenges = listOf("Harga pakan fluktuatif, keterlambatan pengiriman bibit, kualitas bibit tidak seragam."),
            solutions = listOf("Kontrak pasok terjadwal, pembelian kolektif lewat koperasi, seleksi kualitas saat barang tiba.")
        ),
        SupplyChainStage(
            stepNumber = 2,
            title = "Proses Produksi Ternak",
            shortTag = "On-Farm (Budidaya)",
            definition = "Kegiatan inti pemeliharaan ternak di kandang atau padang penggembalaan untuk menghasilkan pertumbuhan, telur, atau susu optimal.",
            activities = listOf(
                "Sanitasi & persiapan kandang (brooding / penyesuaian bakalan).",
                "Pemberian pakan, air minum ad libitum, vaksinasi, dan biosekuriti.",
                "Pencatatan harian (recording bobot, konsumsi pakan, FCR, mortalitas)."
            ),
            actors = listOf("Peternak pengelola", "Anak kandang (operator)", "Dokter hewan / penyuluh lapangan (PPL)"),
            example = "Pemeliharaan ayam pedaging selama 32 hari hingga bobot rata-rata mencapai 1,9 kg dengan FCR 1,48.",
            output = "Ternak hidup siap panen (broiler, sapi potong, kambing), telur segar, atau susu segar.",
            challenges = listOf("Serangan penyakit (AI, ND, PMK), stres panas di kandang, pemborosan pakan."),
            solutions = listOf("Penerapan biosekuriti 3 zona, pengaturan ventilasi/suhu kandang, evaluasi recording harian.")
        ),
        SupplyChainStage(
            stepNumber = 3,
            title = "Panen dan Penanganan Hasil",
            shortTag = "Pascapanen Awal",
            definition = "Proses pemanenan ternak atau hasil ternak dari kandang serta penanganan awal agar mutu tidak rusak sebelum diolah atau dikirim.",
            activities = listOf(
                "Penimbangan dan penangkapan ternak secara tenang agar tidak memar/stres.",
                "Pengumpulan telur dengan egg tray bersih sesuai jadwal harian.",
                "Pemerahan higienis dan pendinginan susu cepat ke tangki pendingin (cooling unit)."
            ),
            actors = listOf("Tim panen kandang", "Petugas sortir (grading)", "Petugas pemeriksaan kesehatan hewan"),
            example = "Ayam dipuasakan pakan 6–8 jam sebelum panen, lalu ditimbang dan dimuat ke keranjang berventilasi pada malam/dini hari.",
            output = "Hasil panen tersortir berdasarkan ukuran, bobot, dan kondisi fisik prima.",
            challenges = listOf("Tingkat susut bobot saat panen tinggi, telur retak, susu cepat asam karena terlambat didinginkan."),
            solutions = listOf("Panen dilakukan saat suhu sejuk (pagi/malam), gunakan kemasan pengaman, dinginkan susu maksimal 2 jam pascaperah.")
        ),
        SupplyChainStage(
            stepNumber = 4,
            title = "Pengolahan dan Pengemasan",
            shortTag = "Hilir (Nilai Tambah)",
            definition = "Proses penyembelihan higienis atau transformasi bahan baku ternak menjadi produk olahan aman, tahan lama, dan bernilai jual lebih tinggi.",
            activities = listOf(
                "Pemotongan di RPH/RPA berizin NKV & bersertifikat Halal.",
                "Pengolahan produk (bakso, sosis, nugget, yogurt, keju, telur asin).",
                "Pengemasan vakum/food-grade serta pelabelan informasi kedaluwarsa."
            ),
            actors = listOf("Rumah Potong Hewan / Unggas (RPH/RPA)", "Industri pengolahan pangan ternak", "UMKM agribisnis & koperasi pengolah"),
            example = "Karkas ayam dipotong per bagian (dada, paha, sayap), dikemas vakum 500 gram, dan dibekukan pada suhu -18°C.",
            output = "Produk daging segar/beku, susu olahan, dan produk turunan berstandar ASUH.",
            challenges = listOf("Kontaminasi silang mikroba, biaya mesin pengolahan tinggi, kemasan kurang menarik."),
            solutions = listOf("Terapkan SOP sanitasi ruang proses (GMP), gunakan jasa RPH mitra, rancang kemasan informatif berlabel Halal/BPOM.")
        ),
        SupplyChainStage(
            stepNumber = 5,
            title = "Distribusi dan Transportasi",
            shortTag = "Logistik",
            definition = "Kegiatan pemindahan dan penyimpanan produk ternak dari lokasi produksi/pengolahan menuju pusat pasar dengan menjaga kualitas suhu dan ketepatan waktu.",
            activities = listOf(
                "Pengangkutan ternak hidup dengan truk berventilasi sesuai kesejahteraan hewan.",
                "Pengiriman daging/susu menggunakan kendaraan berpendingin (cold chain).",
                "Pengaturan rute pengiriman efisien dan pergudangan FIFO (First In First Out)."
            ),
            actors = listOf("Perusahaan logistik rantai dingin", "Sopir angkutan ternak/produk", "Gudang penyimpanan berpendingin (cold storage)"),
            example = "Mobil boks berpendingin bersuhu 2°C mengantarkan susu pasteurisasi dan daging ayam potong dari gudang ke supermarket kota.",
            output = "Produk tiba di pasar tujuan tepat waktu dalam kondisi segar dan aman.",
            challenges = listOf("Kemacetan, rantai dingin terputus saat bongkar muat, kematian ternak hidup selama perjalanan jauh."),
            solutions = listOf("Jadwalkan pengiriman dini hari, pantau suhu termometer boks secara berkala, batasi kepadatan keranjang muat.")
        ),
        SupplyChainStage(
            stepNumber = 6,
            title = "Pedagang Besar dan Pengecer",
            shortTag = "Pemasaran",
            definition = "Titik transaksi dan pemajangan produk oleh agen grosir, pasar tradisional, maupun ritel modern sebelum dibeli oleh masyarakat.",
            activities = listOf(
                "Pembelian partai besar oleh agen/distributor dan pemecahan ukuran kemasan.",
                "Penyimpanan di etalase pendingin (chiller/freezer) atau rak bersih.",
                "Promosi harga, pelayanan pelanggan, serta umpan balik permintaan ke hulu."
            ),
            actors = listOf("Pedagang pengepul & distributor besar", "Pedagang pasar tradisional", "Supermarket, toko daging modern, & penjual online"),
            example = "Toko ritel modern memajang daging sapi kemasan vakum di chiller suhu 0–4°C lengkap dengan label tanggal potong.",
            output = "Produk ternak mudah dijangkau konsumen dengan pilihan ukuran dan harga yang jelas.",
            challenges = listOf("Fluktuasi harga harian, produk menumpuk tidak terjual, fasilitas pendingin kurang memadai di pasar tradisional."),
            solutions = listOf("Kelola stok berbasis data penjualan harian (pre-order), gunakan es/box pendingin higienis, promosi paket bundling.")
        ),
        SupplyChainStage(
            stepNumber = 7,
            title = "Konsumen Akhir",
            shortTag = "Tujuan Akhir",
            definition = "Masyarakat, keluarga, maupun pelaku usaha kuliner (HOREKA) yang membeli dan mengonsumsi produk ternak untuk pemenuhan gizi protein hewani.",
            activities = listOf(
                "Memilih produk yang memenuhi standar ASUH (segar, utuh, label jelas).",
                "Menyimpan dan mengolah produk secara higienis di rumah atau dapur usaha.",
                "Memberikan ulasan/umpan balik kepuasan terhadap mutu dan harga produk."
            ),
            actors = listOf("Rumah tangga", "Hotel, Restoran, dan Katering (HOREKA)", "Institusi penyedia gizi (asrama, rumah sakit)"),
            example = "Ibu rumah tangga membeli telur omega kemasan isi 10 butir dan daging ayam fillet higienis melalui layanan pesan antar lokal.",
            output = "Terpenuhinya kebutuhan protein hewani masyarakat dan tercapainya kepuasan konsumen yang mendorong permintaan berkelanjutan.",
            challenges = listOf("Kurangnya literasi memilih daging/susu aman, sensitivitas terhadap lonjakan harga."),
            solutions = listOf("Edukasi konsumen tentang ciri produk ASUH, hadirkan variasi kemasan hemat, bangun kepercayaan merek lokal.")
        )
    )

    val videos: List<VideoResource> = listOf(
        VideoResource(
            id = "vid_intro",
            category = "Pengenalan Agribisnis Ternak",
            title = "Konsep Dasar & Alur Rantai Pasok Agribisnis Ternak",
            description = "Memahami keterkaitan subsistem hulu, budidaya on-farm, pengolahan, hingga pemasaran produk peternakan di SMK.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=dasar+agribisnis+ternak+SMK+rantai+pasok",
            thumbnailRes = R.drawable.img_hero_peternakan
        ),
        VideoResource(
            id = "vid_broiler",
            category = "Peternakan Ayam Pedaging",
            title = "Manajemen Budidaya Ayam Broiler & Kandang Closed House",
            description = "Mengamati penerimaan DOC, manajemen pakan, pengaturan suhu kandang modern, hingga panen broiler efisien.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=manajemen+kandang+closed+house+ayam+pedaging+broiler",
            thumbnailRes = R.drawable.img_ternak_unggas
        ),
        VideoResource(
            id = "vid_sapi",
            category = "Peternakan Sapi Potong",
            title = "Agribisnis Penggemukan Sapi Potong & Pakan Fermentasi",
            description = "Strategi pemilihan bakalan sapi unggul, pembuatan pakan hijauan-konsentrat efisien, dan pemasaran sapi potong.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=usaha+penggemukan+sapi+potong+modern+Indonesia",
            thumbnailRes = R.drawable.img_ternak_ruminansia
        ),
        VideoResource(
            id = "vid_kambing",
            category = "Peternakan Kambing",
            title = "Budidaya Kambing Perah & Pedaging Sistem Terpadu",
            description = "Mengenal pengelolaan kandang panggung bersih, bank pakan hijauan, dan peluang pasar daging serta susu kambing.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=manajemen+peternakan+kambing+etawa+terpadu",
            thumbnailRes = R.drawable.img_ternak_ruminansia
        ),
        VideoResource(
            id = "vid_olahan",
            category = "Pengolahan Hasil Ternak",
            title = "Teknologi Pascapanen & Pengolahan Daging, Susu, dan Telur",
            description = "Proses higienis pengolahan susu pasteurisasi, bakso/sosis daging sapi, dan pengemasan telur berstandar ASUH.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=teknologi+pengolahan+hasil+ternak+susu+telur+daging",
            thumbnailRes = R.drawable.img_ternak_ruminansia
        ),
        VideoResource(
            id = "vid_distribusi",
            category = "Distribusi Produk Ternak",
            title = "Sistem Rantai Dingin (Cold Chain) & Distribusi Produk Ternak",
            description = "Bagaimana logistik berpendingin menjaga kesegaran karkas daging, susu, dan telur sampai ke tangan konsumen.",
            durationLabel = "Referensi YouTube",
            defaultYoutubeUrl = "https://www.youtube.com/results?search_query=rantai+pasok+distribusi+telur+daging+cold+chain+peternakan",
            thumbnailRes = R.drawable.img_distribusi_rantai_pasok
        )
    )

    val caseStudies: List<CaseStudy> = listOf(
        CaseStudy(
            id = "case_broiler",
            commodity = "Ayam Pedaging (Broiler)",
            title = "Studi Kasus 1: Keterlambatan Panen & FCR Membengkak pada Peternakan Broiler",
            illustrationRes = R.drawable.img_ternak_unggas,
            scenario = "Peternakan ayam pedaging berkapasitas 3.000 ekor mengalami keterlambatan pasokan pakan fase grower selama 2 hari akibat macetnya distribusi dari agen pakan. Akibatnya peternak mengganti pakan sementara dengan dedak seadanya. Saat umur 35 hari, bobot rata-rata ayam baru mencapai 1,55 kg (target 2,0 kg), FCR naik menjadi 1,82, dan saat panen banyak ayam mengalami stres karena diangkut siang hari dengan bak terbuka.",
            problems = listOf(
                "Stok pakan fase pertumbuhan sempat kosong 2 hari dan diganti pakan tidak seimbang.",
                "Nilai FCR melonjak ke 1,82 sehingga biaya pakan per kg daging jauh melebihi anggaran.",
                "Panen dan pengangkutan dilakukan pada terik siang hari sehingga terjadi penyusutan bobot dan kematian 4%."
            ),
            causes = listOf(
                "Tidak adanya sistem stok pengaman (safety stock) pakan minimal untuk 3–4 hari.",
                "Ketergantungan pada satu pemasok pakan tanpa jadwal pemesanan terencana.",
                "Manajemen logistik panen tidak memperhatikan suhu lingkungan dan waktu muat."
            ),
            impacts = listOf(
                "Keuntungan peternak turun drastis akibat pemborosan pakan dan susut panen.",
                "Pembeli/RPA mengeluhkan mutu karkas memar dan bobot ayam tidak seragam.",
                "Kepercayaan mitra pembeli berkurang untuk siklus pemeliharaan berikutnya."
            ),
            analysisQuestions = listOf(
                CaseAnalysisQuestion(
                    id = "cb_1",
                    prompt = "Di titik rantai pasok mana sumber masalah pertama kali muncul, dan bagaimana pengaruhnya ke tahap selanjutnya?",
                    sampleGuide = "Masalah bermula di tahap Penyediaan Input Produksi (keterlambatan pakan) yang langsung memengaruhi tahap Produksi Ternak (pertumbuhan lambat, FCR tinggi) hingga tahap Distribusi (panen mundur dan kualitas karkas menurun)."
                ),
                CaseAnalysisQuestion(
                    id = "cb_2",
                    prompt = "Susunlah 3 langkah perbaikan konkret agar kejadian serupa tidak terulang pada siklus berikutnya!",
                    sampleGuide = "1) Sediakan stok penyangga (buffer stock) pakan minimal 4 hari di gudang; 2) Buat jadwal pemesanan ulang otomatis (reorder point) dengan pemasok; 3) Lakukan panen dan transportasi ayam hidup pada malam atau dini hari dengan keranjang tidak terlalu padat."
                )
            )
        ),
        CaseStudy(
            id = "case_sapi",
            commodity = "Sapi Potong",
            title = "Studi Kasus 2: Panjangnya Rantai Perantara Menekan Margin Peternak Sapi Potong",
            illustrationRes = R.drawable.img_ternak_ruminansia,
            scenario = "Kelompok peternak sapi potong di pedesaan memelihara sapi selama 6 bulan dengan pertambahan bobot baik. Namun ketika menjual sapi, mereka menjualnya secara taksiran (tidak ditimbang) melalui 3 tingkat perantara (belantik desa -> pengepul kecamatan -> pedagang besar kota) sebelum masuk RPH. Harga daging di pasar kota tinggi, tetapi peternak hanya menerima margin keuntungan sangat tipis dan sering dibayar tertunda.",
            problems = listOf(
                "Penjualan sapi dilakukan dengan sistem taksir visual tanpa timbangan digital/pita ukur.",
                "Rantai distribusi terlalu panjang (3 lapis perantara) yang masing-masing mengambil margin.",
                "Aliran keuangan terlambat sehingga peternak kesulitan membeli bakalan baru."
            ),
            causes = listOf(
                "Peternak belum tergabung dalam koperasi pemasaran kolektif dan belum memiliki akses langsung ke RPH atau pembeli akhir.",
                "Kurangnya informasi harga pasar daging terkini di tingkat peternak.",
                "Ketiadaan alat timbang ternak di kelompok tani ternak."
            ),
            impacts = listOf(
                "Margin keuntungan lebih banyak dinikmati perantara dibanding peternak produsen.",
                "Harga daging di tingkat konsumen tetap mahal sehingga daya beli menurun.",
                "Motivasi peternak muda untuk mengembangkan skala usaha melemah."
            ),
            analysisQuestions = listOf(
                CaseAnalysisQuestion(
                    id = "cs_1",
                    prompt = "Mengapa penjualan tanpa timbangan (sistem taksir) merugikan efisiensi rantai pasok?",
                    sampleGuide = "Sistem taksir menimbulkan ketidakpastian bobot nyata sehingga peternak berisiko menjual di bawah nilai bobot hidup sebenarnya dan pencatatan ekonomi usaha menjadi tidak akurat."
                ),
                CaseAnalysisQuestion(
                    id = "cs_2",
                    prompt = "Bagaimana strategi memendekkan rantai pasok sapi potong agar peternak dan konsumen sama-sama diuntungkan?",
                    sampleGuide = "Peternak membentuk koperasi/kelompok pemasaran untuk mengonsolidasikan sapi siap potong, menggunakan timbangan resmi, bermitra langsung dengan RPH berstandar Halal/NKV, serta memasok langsung ke pedagang daging atau katering dengan kontrak harga transparan."
                )
            )
        ),
        CaseStudy(
            id = "case_telur",
            commodity = "Telur Ayam Ras",
            title = "Studi Kasus 3: Kerusakan Fisik & Penurunan Mutu Telur Selama Distribusi",
            illustrationRes = R.drawable.img_distribusi_rantai_pasok,
            scenario = "Sebuah peternakan ayam petelur menghasilkan 8.000 butir telur per hari. Namun sekitar 7% telur mengalami retak atau pecah dalam perjalanan menuju pasar antar-kabupaten karena ditumpuk terlalu tinggi menggunakan ikatan plastik sederhana tanpa pengaman getaran. Selain itu, telur yang tersimpan lama di gudang pengecer tanpa rotasi FIFO mulai mengalami penurunan kualitas putih telur.",
            problems = listOf(
                "Tingkat kerusakan (telur retak/pecah) mencapai 7% selama pengangkutan.",
                "Pengemasan belum menggunakan sekat pelindung standar dan tumpukan terlalu tinggi.",
                "Penyimpanan di pedagang tidak menerapkan prinsip FIFO (First In First Out)."
            ),
            causes = listOf(
                "Penggunaan kemasan yang rapuh untuk menekan biaya bungkus jangka pendek.",
                "Kurangnya edukasi penataan muatan kendaraan dan manajemen stok di tingkat pengecer."
            ),
            impacts = listOf(
                "Kehilangan pendapatan akibat telur retak harus dijual obral dengan harga jauh di bawah standar.",
                "Telur yang terlalu lama disimpan menurunkan kesegaran dan kepuasan konsumen."
            ),
            analysisQuestions = listOf(
                CaseAnalysisQuestion(
                    id = "ct_1",
                    prompt = "Hitunglah berapa butir telur yang rusak setiap hari dari produksi 8.000 butir jika tingkat kerusakan mencapai 7%, dan jelaskan dampaknya!",
                    sampleGuide = "7% x 8.000 butir = 560 butir telur rusak per hari. Dalam sebulan (30 hari), kerugian mencapai 16.800 butir telur yang kehilangan harga jual penuh, belum termasuk risiko kontaminasi telur lain."
                ),
                CaseAnalysisQuestion(
                    id = "ct_2",
                    prompt = "Rekomendasikan perbaikan pengemasan dan manajemen stok agar susut telur turun di bawah 1%!",
                    sampleGuide = "Gunakan egg tray kertas/plastik kokoh bersusun maksimal 5–6 tingkat dengan pengikat stabil, pisahkan telur berdasarkan ukuran (grading), terapkan kode tanggal panen dan sistem FIFO dari kandang hingga toko pengecer."
                )
            )
        )
    )
}
