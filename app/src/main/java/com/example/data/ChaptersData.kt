package com.example.data

import com.example.R
import com.example.model.ChapterSection
import com.example.model.ComprehensionQuestion
import com.example.model.LearningChapter

object ChaptersData {
    val chapters: List<LearningChapter> = listOf(
        LearningChapter(
            id = 1,
            numberLabel = "BAB 1",
            title = "Pengenalan Rantai Pasok Agribisnis Ternak",
            subtitle = "Konsep hulu-hilir, pelaku utama, dan nilai tambah dalam usaha peternakan.",
            durationMinutes = 15,
            illustrationRes = R.drawable.img_hero_peternakan,
            illustrationCaption = "Ekosistem rantai pasok peternakan menghubungkan penyedia input, peternak, pengolah, hingga konsumen.",
            triggerQuestion = "Pernahkah kamu berpikir bagaimana daging ayam atau susu segar di warung dekat rumahmu bisa sampai dengan aman, bersih, dan layak konsumsi?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Pengertian Rantai Pasok Agribisnis Ternak",
                    body = "Rantai pasok (supply chain) agribisnis ternak adalah jaringan terpadu yang mencakup seluruh alur barang, informasi, dan keuangan mulai dari penyediaan sarana produksi (hulu), budidaya ternak di kandang (on-farm), pengolahan hasil, hingga distribusi ke tangan konsumen akhir (hilir).",
                    keyPoints = listOf(
                        "Aliran Produk: bergerak dari hulu (bibit, pakan) ke hilir (daging, telur, susu).",
                        "Aliran Informasi: permintaan pasar, standar mutu, dan harga bergerak bolak-balik.",
                        "Aliran Keuangan: pembayaran dari konsumen kembali ke pedagang, pengolah, dan peternak."
                    )
                ),
                ChapterSection(
                    heading = "2. Tiga Subsistem Utama Agribisnis",
                    body = "Dalam agribisnis peternakan, kegiatan usaha terbagi menjadi tiga subsistem yang saling bergantung. Jika satu subsistem terhambat, seluruh rantai pasok akan terdampak.",
                    keyPoints = listOf(
                        "Agribisnis Hulu: penyedia DOC/bakalan, pabrik pakan, obat hewan, dan peralatan kandang.",
                        "Agribisnis On-Farm (Budidaya): pemeliharaan ternak pedaging, petelur, perah, dan pembibitan.",
                        "Agribisnis Hilir: Rumah Potong Hewan (RPH), pabrik pengolahan susu/daging, distributor, dan ritel."
                    )
                ),
                ChapterSection(
                    heading = "3. Mengapa Rantai Pasok Penting?",
                    body = "Produk ternak bersifat mudah rusak (perishable), membutuhkan penanganan higienis, dan dipengaruhi musim serta fluktuasi harga. Rantai pasok yang tertata menjamin keamanan pangan (ASUH: Aman, Sehat, Utuh, Halal) serta meningkatkan keuntungan peternak."
                )
            ),
            realWorldExample = "Contoh Nyata di Sulawesi Selatan: Peternak sapi potong di Kabupaten Bone membeli bakalan dari pasar hewan lokal, memanfaatkan hijauan dan dedak padi sebagai pakan, bermitra dengan RPH berstandar halal, lalu menyalurkan daging segar ke pasar tradisional dan katering di kota Makassar.",
            summaryPoints = listOf(
                "Rantai pasok agribisnis ternak menghubungkan hulu, budidaya (on-farm), dan hilir.",
                "Terdapat tiga aliran utama: barang/produk, informasi pasar, dan keuangan.",
                "Produk ternak mudah rusak sehingga membutuhkan koordinasi cepat dan prinsip ASUH."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c1_q1",
                    question = "Apa fokus utama kegiatan pada subsistem agribisnis hulu peternakan?",
                    options = listOf(
                        "Menjual bakso dan sosis langsung ke konsumen",
                        "Menyediakan bibit ternak, pakan, vitamin, dan peralatan kandang",
                        "Mengangkut daging beku ke supermarket",
                        "Melakukan penyembelihan di Rumah Potong Hewan"
                    ),
                    correctIndex = 1,
                    explanation = "Subsistem hulu menyediakan sarana produksi (input) seperti DOC/bakalan, pakan, obat-obatan, dan teknologi kandang."
                ),
                ComprehensionQuestion(
                    id = "c1_q2",
                    question = "Aliran apa saja yang terjadi sepanjang rantai pasok agribisnis ternak?",
                    options = listOf(
                        "Hanya aliran barang fisik dari kandang ke pasar",
                        "Aliran produk, informasi, dan keuangan secara terpadu",
                        "Hanya aliran uang dari bank ke peternak",
                        "Aliran limbah kandang tanpa nilai ekonomi"
                    ),
                    correctIndex = 1,
                    explanation = "Rantai pasok modern selalu mengelola tiga aliran sekaligus: barang, informasi permintaan/mutu, dan transaksi keuangan."
                )
            )
        ),
        LearningChapter(
            id = 2,
            numberLabel = "BAB 2",
            title = "Penyediaan Input Produksi",
            subtitle = "Bibit unggul, pakan berkualitas, obat-obatan, serta sarana kandang yang tepat.",
            durationMinutes = 18,
            illustrationRes = R.drawable.img_ternak_unggas,
            illustrationCaption = "Input produksi unggulan seperti DOC sehat, pakan seimbang, dan biosekuriti menentukan keberhasilan panen.",
            triggerQuestion = "Mengapa dua peternak ayam dengan jumlah bibit yang sama bisa menghasilkan bobot panen dan biaya pakan yang sangat berbeda?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Pengadaan Bibit Ternak Unggul",
                    body = "Kualitas bibit menentukan potensi pertumbuhan dan daya tahan ternak. Pada unggas dikenal Day Old Chick (DOC) dari perusahaan pembibitan (breeding farm), sedangkan pada ruminansia dikenal bakalan sapi/kambing yang sehat dan memiliki catatan genetik baik.",
                    keyPoints = listOf(
                        "Ciri DOC baik: aktif, mata cerah, pusar menutup rapat, bobot seragam (±37–42 gram).",
                        "Ciri bakalan sapi baik: nafsu makan tinggi, tubuh proporsional, bebas penyakit menular."
                    )
                ),
                ChapterSection(
                    heading = "2. Penyediaan Pakan dan Air Minum",
                    body = "Biaya pakan menyumbang 60%–75% dari total biaya produksi peternakan. Pakan harus memenuhi kebutuhan energi, protein, vitamin, dan mineral sesuai fase umur ternak (starter, grower, finisher).",
                    keyPoints = listOf(
                        "Pakan konsentrat pabrikan atau racikan mandiri (self-mixing) berbahan jagung, dedak, bungkil kedelai.",
                        "Pakan hijauan (rumput gajah, odot, leguminosa) dan silase/fermentasi untuk ruminansia.",
                        "Air minum bersih dan bebas bakteri E. coli harus tersedia ad libitum (terus-menerus)."
                    )
                ),
                ChapterSection(
                    heading = "3. Obat-obatan, Vaksin, dan Peralatan Kandang",
                    body = "Input kesehatan meliputi vaksin (ND, AI, PMK), vitamin antistres, dan disinfektan biosekuriti. Peralatan kandang mencakup tempat pakan (feeder), tempat minum (drinker), pemanas (brooder), kipas ventilasi, dan timbangan ternak."
                )
            ),
            realWorldExample = "Contoh Nyata: Peternak ayam broiler bermitra dengan pemasok bersertifikat untuk memastikan DOC tiba tepat waktu tanpa dehidrasi perjalanan, sekaligus memesan pakan starter dan finisher secara terjadwal agar tidak terjadi kekosongan pakan di gudang.",
            summaryPoints = listOf(
                "Keberhasilan budidaya sangat dipengaruhi mutu bibit, pakan, kesehatan, dan peralatan.",
                "Pakan merupakan komponen biaya terbesar (60%–75%) sehingga ketepatan nutrisi sangat krusial.",
                "Keterlambatan pasokan input dapat menurunkan pertumbuhan dan meningkatkan mortalitas ternak."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c2_q1",
                    question = "Berapa rata-rata porsi biaya pakan terhadap total biaya produksi usaha peternakan?",
                    options = listOf(
                        "10% – 20%",
                        "25% – 35%",
                        "60% – 75%",
                        "90% – 95%"
                    ),
                    correctIndex = 2,
                    explanation = "Pakan merupakan komponen biaya terbesar dalam budidaya ternak, umumnya berkisar 60% hingga 75% dari total biaya produksi."
                ),
                ComprehensionQuestion(
                    id = "c2_q2",
                    question = "Manakah yang termasuk kriteria bibit DOC (Day Old Chick) yang berkualitas baik?",
                    options = listOf(
                        "Bulu basah dan lesu di sudut kotak",
                        "Gerakan lincah, mata jernih, pusar kering dan tertutup baik",
                        "Bobot sangat bervariasi dari 20 g sampai 50 g",
                        "Paruh bengkok dan kaki pucat"
                    ),
                    correctIndex = 1,
                    explanation = "DOC berkualitas tinggi terlihat aktif/lincah, mata cerah, bulu kering mengembang, bobot seragam, dan pusar menutup sempurna."
                )
            )
        ),
        LearningChapter(
            id = 3,
            numberLabel = "BAB 3",
            title = "Proses Produksi Ternak",
            subtitle = "Manajemen pemeliharaan, biosekuriti, pencatatan (recording), hingga panen tepat waktu.",
            durationMinutes = 20,
            illustrationRes = R.drawable.img_ternak_ruminansia,
            illustrationCaption = "Manajemen pemeliharaan yang disiplin menjaga kesehatan sapi, kambing, dan unggas hingga masa panen.",
            triggerQuestion = "Mengapa pencatatan harian (recording) di kandang sama pentingnya dengan pemberian pakan yang mahal?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Persiapan Kandang dan Lingkungan",
                    body = "Sebelum ternak masuk (chick-in atau kedatangan bakalan), kandang harus dibersihkan, dicuci, disemprot disinfektan, dan diistirahatkan (masa kosong kandang minimal 14 hari untuk memutus siklus penyakit). Suhu, kelembapan, dan sirkulasi udara diatur sesuai kebutuhan biologis ternak."
                ),
                ChapterSection(
                    heading = "2. Manajemen Pemeliharaan Harian",
                    body = "Pemeliharaan harian mencakup pemberian pakan terjadwal, pengecekan kualitas air minum, pengamatan tingkah laku ternak, pembersihan kotoran/litter, dan program vaksinasi tepat jadwal.",
                    keyPoints = listOf(
                        "Biosekuriti 3 Zona: pembatasan tamu, celup alas kaki/kendaraan, sanitasi pekerja kandang.",
                        "Pencatatan (Recording): mencatat konsumsi pakan, pertambahan bobot badan (ADG), angka kematian, dan Feed Conversion Ratio (FCR)."
                    )
                ),
                ChapterSection(
                    heading = "3. Panen dan Penanganan Awal Hasil Ternak",
                    body = "Panen dilakukan ketika ternak mencapai bobot atau umur ekonomis (misalnya broiler umur 30–35 hari bobot 1,8–2,2 kg). Pada ayam petelur dan sapi perah, panen dilakukan setiap hari secara higienis agar produk tidak terkontaminasi."
                )
            ),
            realWorldExample = "Contoh Nyata: Peternak mencatat nilai FCR (Feed Conversion Ratio) broiler sebesar 1,48 yang berarti hanya dibutuhkan 1,48 kg pakan untuk menghasilkan 1 kg bobot ayam hidup. Angka FCR yang rendah menandakan proses produksi sangat efisien.",
            summaryPoints = listOf(
                "Persiapan kandang dan masa istirahat kandang memutus rantai penyakit.",
                "Biosekuriti dan pencatatan harian (recording) wajib dilakukan untuk memantau FCR dan mortalitas.",
                "Penanganan saat panen harus tenang untuk menghindari stres dan memar pada ternak."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c3_q1",
                    question = "Apa arti nilai FCR (Feed Conversion Ratio) sebesar 1,5 pada ayam pedaging?",
                    options = listOf(
                        "Setiap 1 kg pakan menghasilkan 1,5 kg daging",
                        "Dibutuhkan 1,5 kg pakan untuk menghasilkan 1 kg bobot ayam hidup",
                        "Ayam dipanen pada umur 1,5 bulan",
                        "Keuntungan peternak sebesar 1,5 kali modal"
                    ),
                    correctIndex = 1,
                    explanation = "FCR adalah perbandingan jumlah pakan yang dikonsumsi (kg) dibagi pertambahan bobot badan yang dihasilkan (kg). Semakin kecil FCR, semakin efisien."
                ),
                ComprehensionQuestion(
                    id = "c3_q2",
                    question = "Tujuan utama penerapan biosekuriti di area peternakan adalah...",
                    options = listOf(
                        "Membuat tampilan kandang lebih mewah",
                        "Mencegah masuk dan menyebarnya bibit penyakit ke dalam peternakan",
                        "Menambah jumlah pedagang perantara",
                        "Mengurangi kebutuhan air minum ternak"
                    ),
                    correctIndex = 1,
                    explanation = "Biosekuriti adalah serangkaian tindakan sanitasi, isolasi, dan pengendalian lalu lintas untuk mencegah penyakit masuk atau keluar kandang."
                )
            )
        ),
        LearningChapter(
            id = 4,
            numberLabel = "BAB 4",
            title = "Pengolahan Hasil Ternak",
            subtitle = "Peningkatan nilai tambah, higiene sanitasi, pengemasan, dan standar ASUH.",
            durationMinutes = 18,
            illustrationRes = R.drawable.img_ternak_ruminansia,
            illustrationCaption = "Pengolahan higienis susu, daging, dan telur memperpanjang daya simpan sekaligus menaikkan harga jual.",
            triggerQuestion = "Mengapa susu pasteurisasi kemasan botol memiliki nilai jual jauh lebih tinggi dibandingkan susu mentah yang baru diperah?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Penanganan Pascapanen Primer",
                    body = "Produk ternak mentah seperti daging segar, susu segar, dan telur sangat rentan terhadap pertumbuhan mikroba. Penanganan pascapanen meliputi pembersihan telur (tanpa merusak lapisan kutikula), pendinginan susu pada suhu ≤4°C, dan pelayuan/pendinginan karkas di Rumah Potong Hewan (RPH/RPA)."
                ),
                ChapterSection(
                    heading = "2. Pengolahan untuk Nilai Tambah (Value Added)",
                    body = "Pengolahan mengubah bahan baku ternak menjadi produk bernilai ekonomi lebih tinggi dan berumur simpan lebih panjang.",
                    keyPoints = listOf(
                        "Olahan Daging: bakso, sosis, nugget, abon daging, daging potong beku (frozen cut).",
                        "Olahan Susu: susu pasteurisasi, yogurt, keju, kefir, permen karamel susu.",
                        "Olahan Telur: telur asin, tepung telur, telur pindang, telur omega-3 kemasan higienis."
                    )
                ),
                ChapterSection(
                    heading = "3. Pengemasan, Pelabelan, dan Standar Mutu",
                    body = "Kemasan vakum atau food-grade melindungi produk dari oksidasi dan kontaminasi. Label wajib memuat nama produk, komposisi, tanggal kedaluwarsa, izin edar (P-IRT/BPOM), sertifikat Halal, serta Nomor Kontrol Veteriner (NKV) untuk menjamin prinsip ASUH."
                )
            ),
            realWorldExample = "Contoh Nyata: Kelompok peternak kambing perah mengolah susu segar menjadi yogurt aneka rasa dan susu pasteurisasi dalam botol 250 ml. Harga jual per liter meningkat hingga dua kali lipat dan produk tahan hingga 10 hari di lemari pendingin.",
            summaryPoints = listOf(
                "Penanganan pascapanen yang cepat menjaga mutu fisik dan mikrobiologis produk ternak.",
                "Pengolahan menciptakan nilai tambah (value added) dan memperpanjang masa simpan.",
                "Standar ASUH, kemasan higienis, label Halal, dan NKV meningkatkan kepercayaan konsumen."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c4_q1",
                    question = "Apa kepanjangan prinsip mutu pangan asal hewan ASUH?",
                    options = listOf(
                        "Asli, Segar, Unggul, Hemat",
                        "Aman, Sehat, Utuh, Halal",
                        "Aktif, Sehat, Unik, Higienis",
                        "Aman, Stabil, Umum, Harian"
                    ),
                    correctIndex = 1,
                    explanation = "ASUH berarti Aman (bebas bahaya biologi/kimia/fisik), Sehat (bergizi), Utuh (tidak dicampur/dipalsukan), dan Halal."
                ),
                ComprehensionQuestion(
                    id = "c4_q2",
                    question = "Manakah manfaat utama pengolahan susu segar menjadi yogurt atau susu pasteurisasi?",
                    options = listOf(
                        "Menurunkan kadar gizi agar murah",
                        "Memperpanjang daya simpan dan meningkatkan nilai jual produk",
                        "Menghilangkan kewajiban pengemasan",
                        "Mengurangi jumlah konsumen di kota"
                    ),
                    correctIndex = 1,
                    explanation = "Pengolahan membunuh mikroba patogen, memperpanjang masa simpan, dan memberikan nilai tambah ekonomi bagi pelaku usaha."
                )
            )
        ),
        LearningChapter(
            id = 5,
            numberLabel = "BAB 5",
            title = "Distribusi dan Pemasaran",
            subtitle = "Pelaku distribusi, rantai dingin (cold chain), saluran pemasaran, dan strategi promosi.",
            durationMinutes = 18,
            illustrationRes = R.drawable.img_distribusi_rantai_pasok,
            illustrationCaption = "Rantai dingin dan jaringan pemasaran modern memastikan produk ternak tiba segar di meja konsumen.",
            triggerQuestion = "Mengapa produk daging segar yang dikirim lintas daerah wajib menggunakan kendaraan berpendingin?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Pelaku dalam Saluran Distribusi Ternak",
                    body = "Produk ternak berpindah dari peternak ke konsumen melalui berbagai pelaku usaha. Panjang pendeknya saluran distribusi memengaruhi harga jual dan kesegaran produk.",
                    keyPoints = listOf(
                        "Saluran Langsung (0 Tingkat): Peternak menjual langsung ke konsumen (pasar tani, media sosial, katering).",
                        "Saluran Pendek (1 Tingkat): Peternak -> Pengecer/Supermarket -> Konsumen.",
                        "Saluran Panjang (2–3 Tingkat): Peternak -> Pengepul -> Pedagang Besar -> Pengecer -> Konsumen."
                    )
                ),
                ChapterSection(
                    heading = "2. Sistem Rantai Dingin (Cold Chain)",
                    body = "Daging, susu, dan olahan beku memerlukan suhu terkendali (0–4°C untuk produk dingin/chilled, dan ≤ -18°C untuk produk beku/frozen) sejak selesai diproses, selama pengangkutan, hingga etalase toko agar bakteri pembusuk tidak berkembang."
                ),
                ChapterSection(
                    heading = "3. Pemasaran Modern dan Kemitraan",
                    body = "Peternak SMK masa kini dapat memanfaatkan pemasaran digital (WhatsApp Business, marketplace lokal, media sosial), kontrak pasok rutin dengan hotel/restoran/katering (HOREKA), serta koperasi peternak untuk memperkuat posisi tawar harga."
                )
            ),
            realWorldExample = "Contoh Nyata: Pengelola peternakan ayam petelur memasok telur segar langsung ke toko kue dan warung kelontong menggunakan rak telur (egg tray) tertutup dan kendaraan tertutup yang dijadwalkan setiap dua hari sekali untuk menekan persentase telur retak.",
            summaryPoints = listOf(
                "Saluran distribusi dapat berbentuk langsung, pendek, atau panjang sesuai target pasar.",
                "Cold chain menjaga kualitas daging dan susu tetap segar selama pengiriman.",
                "Pemasaran digital dan kontrak HOREKA membantu peternak memperoleh harga lebih adil."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c5_q1",
                    question = "Apa fungsi utama sistem rantai dingin (cold chain) pada distribusi daging dan susu?",
                    options = listOf(
                        "Mempercepat pertumbuhan bakteri agar daging empuk",
                        "Menjaga suhu tetap rendah sehingga kesegaran dan keamanan produk terjaga",
                        "Mengganti fungsi pakan di kandang",
                        "Menaikkan berat produk dengan menambahkan air"
                    ),
                    correctIndex = 1,
                    explanation = "Cold chain mempertahankan suhu rendah secara konsisten dari pengolahan hingga konsumen agar mikroba pembusuk terhambat."
                ),
                ComprehensionQuestion(
                    id = "c5_q2",
                    question = "Jika peternak menjual telur ayam langsung ke ibu rumah tangga melalui grup WhatsApp desa, saluran distribusi tersebut termasuk...",
                    options = listOf(
                        "Saluran panjang tiga tingkat",
                        "Saluran langsung (zero-level channel)",
                        "Saluran ekspor internasional",
                        "Saluran grosir bertingkat"
                    ),
                    correctIndex = 1,
                    explanation = "Penjualan langsung dari produsen (peternak) ke konsumen akhir tanpa perantara disebut saluran distribusi langsung."
                )
            )
        ),
        LearningChapter(
            id = 6,
            numberLabel = "BAB 6",
            title = "Efisiensi Rantai Pasok",
            subtitle = "Analisis biaya, pengurangan susut/risiko, kemitraan adil, dan agribisnis berkelanjutan.",
            durationMinutes = 17,
            illustrationRes = R.drawable.img_distribusi_rantai_pasok,
            illustrationCaption = "Efisiensi rantai pasok menyelaraskan biaya, mutu, waktu panen, dan pengurangan limbah.",
            triggerQuestion = "Bagaimana cara peternak kecil meningkatkan keuntungan tanpa harus menaikkan harga daging secara berlebihan kepada pembeli?",
            coreSections = listOf(
                ChapterSection(
                    heading = "1. Prinsip Dasar Efisiensi Rantai Pasok",
                    body = "Rantai pasok efisien adalah rantai pasok yang mampu menyampaikan produk berkualitas tinggi tepat waktu dengan biaya logistik dan produksi serendah mungkin serta tingkat kehilangan/susut hasil (shrinkage) yang minimal."
                ),
                ChapterSection(
                    heading = "2. Strategi Meningkatkan Efisiensi Agribisnis Ternak",
                    body = "Setiap titik dalam rantai pasok memiliki peluang penghematan dan peningkatan mutu yang dapat dikelola secara terukur.",
                    keyPoints = listOf(
                        "Efisiensi Input: pembelian pakan berkelompok lewat koperasi atau pemanfaatan pakan lokal terfermentasi.",
                        "Efisiensi Budidaya: menekan FCR dan mortalitas melalui kandang nyaman dan biosekuriti ketat.",
                        "Efisiensi Logistik: memangkas perantara tidak perlu, konsolidasi pengiriman, dan kemasan anti-rusak.",
                        "Ekonomi Sirkular: mengolah kotoran ternak menjadi pupuk organik (kompos) atau biogas untuk sumber pendapatan tambahan."
                    )
                ),
                ChapterSection(
                    heading = "3. Kemitraan dan Digitalisasi Pencatatan",
                    body = "Kemitraan inti-plasma atau kelompok tani ternak menciptakan kepastian pasokan input dan jaminan penyerapan panen. Penggunaan aplikasi pencatatan keuangan dan stok membantu peternak mengambil keputusan berbasis data nyata."
                )
            ),
            realWorldExample = "Contoh Nyata: Sebuah kelompok peternak di Bone menggabungkan pembelian konsentrat sapi secara kolektif sehingga mendapat diskon 12%, lalu mengolah feses sapi menjadi pupuk kompos bagi petani jagung sekitar yang juga menjadi pemasok jerami jagung bagi ternak mereka.",
            summaryPoints = listOf(
                "Efisiensi rantai pasok menekan biaya produksi, susut produk, dan waktu pengiriman.",
                "Pengurangan perantara berlebih dan pembelian input kolektif meningkatkan margin peternak.",
                "Pemanfaatan limbah menjadi kompos/biogas mendukung agribisnis ternak yang berkelanjutan."
            ),
            practiceQuestions = listOf(
                ComprehensionQuestion(
                    id = "c6_q1",
                    question = "Langkah manakah yang paling efektif meningkatkan efisiensi biaya pada rantai pasok pakan peternak rakyat?",
                    options = listOf(
                        "Mengurangi jatah minum ternak setiap hari",
                        "Membeli pakan secara kolektif melalui koperasi dan memanfaatkan bahan pakan lokal berkualitas",
                        "Menambah jumlah perantara saat membeli pakan",
                        "Membiarkan pakan tersimpan di tempat lembap"
                    ),
                    correctIndex = 1,
                    explanation = "Pembelian kolektif memberi harga grosir lebih murah, sedangkan pemanfaatan bahan lokal teruji menekan ketergantungan pakan mahal."
                ),
                ComprehensionQuestion(
                    id = "c6_q2",
                    question = "Mengolah kotoran sapi menjadi pupuk kompos untuk dijual ke petani sekitar merupakan contoh penerapan...",
                    options = listOf(
                        "Pemborosan tenaga kerja",
                        "Ekonomi sirkular yang menambah efisiensi dan pendapatan usaha",
                        "Penurunan mutu daging sapi",
                        "Distribusi panjang tanpa nilai tambah"
                    ),
                    correctIndex = 1,
                    explanation = "Ekonomi sirkular mengubah limbah ternak menjadi produk bernilai ekonomi (pupuk/biogas) sekaligus menjaga kebersihan lingkungan."
                )
            )
        )
    )
}
