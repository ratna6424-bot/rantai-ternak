package com.example.data

import com.example.model.SimulationOption
import com.example.model.SimulationStep
import com.example.model.SimulationSummary

object SimulationData {

    val disclaimerNote = "Catatan Edukatif: Seluruh angka biaya, waktu panen, dan skor dalam simulasi ini adalah data model pembelajaran untuk melatih analisis keputusan rantai pasok, bukan harga pasar aktual."

    val steps: List<SimulationStep> = listOf(
        SimulationStep(
            index = 0,
            stageTitle = "1. Pemasok Bibit (DOC)",
            prompt = "Kamu akan memulai siklus usaha 1.000 ekor ayam pedaging. Pemasok DOC mana yang kamu pilih?",
            options = listOf(
                SimulationOption(
                    id = "doc_a",
                    label = "Breeding Farm Bersertifikat (Grade A)",
                    description = "Harga sedikit lebih tinggi, namun DOC seragam, aktif, dan bebas penyakit bawaan.",
                    costImpact = 500,
                    costScore = 76,
                    timeScore = 92,
                    qualityScore = 95,
                    riskScore = 92,
                    consequenceNote = "Pertumbuhan seragam dan angka kematian minggu pertama sangat rendah."
                ),
                SimulationOption(
                    id = "doc_b",
                    label = "Pemasok Umum Campuran (Grade B)",
                    description = "Harga sedang, bobot DOC agak bervariasi dan perlu sortir ekstra di awal.",
                    costImpact = 0,
                    costScore = 82,
                    timeScore = 75,
                    qualityScore = 72,
                    riskScore = 68,
                    consequenceNote = "Perlu perhatian ekstra pada anak ayam berukuran kecil agar tidak tertinggal."
                ),
                SimulationOption(
                    id = "doc_c",
                    label = "Bibit Murah Tanpa Sertifikat Jelas",
                    description = "Harga paling murah, namun riwayat vaksin indukan dan ketepatan pengiriman tidak terjamin.",
                    costImpact = -400,
                    costScore = 58,
                    timeScore = 52,
                    qualityScore = 45,
                    riskScore = 35,
                    consequenceNote = "Risiko kematian awal tinggi dan ukuran ayam saat panen tidak seragam."
                )
            )
        ),
        SimulationStep(
            index = 1,
            stageTitle = "2. Pemasok Pakan",
            prompt = "Bagaimana strategi pengadaan pakan starter & finisher untuk menjaga biaya dan FCR?",
            options = listOf(
                SimulationOption(
                    id = "pakan_a",
                    label = "Pakan Pabrikan Berkualitas via Koperasi (Stok Penyangga 4 Hari)",
                    description = "Nutrisi terukur, harga kolektif lebih hemat, dan aman dari risiko kehabisan stok.",
                    costImpact = -400,
                    costScore = 92,
                    timeScore = 90,
                    qualityScore = 90,
                    riskScore = 92,
                    consequenceNote = "FCR stabil rendah (1,48) dan tidak pernah terjadi keterlambatan makan."
                ),
                SimulationOption(
                    id = "pakan_b",
                    label = "Beli Eceran Mingguan ke Toko Sapronak",
                    description = "Fleksibel tanpa modal besar di awal, namun harga per karung lebih tinggi.",
                    costImpact = 600,
                    costScore = 65,
                    timeScore = 72,
                    qualityScore = 78,
                    riskScore = 68,
                    consequenceNote = "Margin menipis karena harga pakan eceran lebih mahal."
                ),
                SimulationOption(
                    id = "pakan_c",
                    label = "Campur Pakan Seadanya Tanpa Uji Nutrisi",
                    description = "Harga bahan murah, namun kandungan protein dan energi tidak konsisten.",
                    costImpact = 900,
                    costScore = 45,
                    timeScore = 50,
                    qualityScore = 48,
                    riskScore = 40,
                    consequenceNote = "Pertumbuhan lambat, FCR membengkak di atas 1,85, panen mundur."
                )
            )
        ),
        SimulationStep(
            index = 2,
            stageTitle = "3. Pengelolaan Kandang",
            prompt = "Tentukan standar sanitasi dan tata kelola lingkungan kandang sebelum ayam masuk.",
            options = listOf(
                SimulationOption(
                    id = "kandang_a",
                    label = "Kosong Kandang 14 Hari + Ventilasi & Sekat Suhu Optimal",
                    description = "Disinfeksi menyeluruh, pemanas brooder terkalibrasi, dan kepadatan ideal.",
                    costImpact = -200,
                    costScore = 88,
                    timeScore = 88,
                    qualityScore = 94,
                    riskScore = 94,
                    consequenceNote = "Udara kandang segar, minim stres panas, dan penyakit pernapasan terkendali."
                ),
                SimulationOption(
                    id = "kandang_b",
                    label = "Kandang Terbuka Standar (Kosong Kandang 7 Hari)",
                    description = "Pembersihan cukup baik, mengandalkan angin alami dengan tirai manual.",
                    costImpact = 0,
                    costScore = 78,
                    timeScore = 78,
                    qualityScore = 76,
                    riskScore = 70,
                    consequenceNote = "Cukup efisien, tetapi tetap rentan saat cuaca ekstrem berubah."
                ),
                SimulationOption(
                    id = "kandang_c",
                    label = "Langsung Isi Ulang Tanpa Masa Istirahat & Padat Populasi",
                    description = "Menghemat waktu jeda kandang dan menambah jumlah ekor melebihi kapasitas.",
                    costImpact = 700,
                    costScore = 48,
                    timeScore = 58,
                    qualityScore = 45,
                    riskScore = 30,
                    consequenceNote = "Penumpukan amonia dan bibit penyakit memicu mortalitas tinggi."
                )
            )
        ),
        SimulationStep(
            index = 3,
            stageTitle = "4. Strategi Pemeliharaan",
            prompt = "Bagaimana kamu menjalankan pengawasan harian dan pencegahan penyakit?",
            options = listOf(
                SimulationOption(
                    id = "rawat_a",
                    label = "Biosekuriti 3 Zona + Vaksinasi Tepat Jadwal + Recording Harian",
                    description = "Memantau konsumsi pakan, air minum bersih, dan bobot mingguan secara teratur.",
                    costImpact = -300,
                    costScore = 90,
                    timeScore = 90,
                    qualityScore = 94,
                    riskScore = 95,
                    consequenceNote = "Masalah kesehatan terdeteksi dini sebelum menyebar ke seluruh flok."
                ),
                SimulationOption(
                    id = "rawat_b",
                    label = "Pemeliharaan Rutin Tanpa Recording Terstruktur",
                    description = "Pakan dan vaksin diberikan, namun tidak mencatat ADG dan FCR mingguan.",
                    costImpact = 200,
                    costScore = 70,
                    timeScore = 74,
                    qualityScore = 74,
                    riskScore = 64,
                    consequenceNote = "Sulit mengevaluasi pemborosan pakan di tengah siklus pemeliharaan."
                ),
                SimulationOption(
                    id = "rawat_c",
                    label = "Tanpa Vaksinasi & Pengunjung Bebas Masuk Kandang",
                    description = "Menghemat biaya obat awal dan tidak membatasi lalu lintas orang.",
                    costImpact = 850,
                    costScore = 42,
                    timeScore = 50,
                    qualityScore = 44,
                    riskScore = 25,
                    consequenceNote = "Sangat rentan wabah penyakit menular yang dapat menggagalkan panen."
                )
            )
        ),
        SimulationStep(
            index = 4,
            stageTitle = "5. Waktu Panen",
            prompt = "Kapan dan pada kondisi apa kamu menjadwalkan panen ayam pedaging?",
            options = listOf(
                SimulationOption(
                    id = "panen_a",
                    label = "Panen Tepat Bobot Ideal (32 Hari, Malam/Dini Hari)",
                    description = "Ayam dipuasakan 6–8 jam dan dipanen saat suhu sejuk untuk mencegah stres.",
                    costImpact = -250,
                    costScore = 92,
                    timeScore = 94,
                    qualityScore = 92,
                    riskScore = 90,
                    consequenceNote = "Susut bobot minimal, FCR optimal, dan daging bersih tanpa memar."
                ),
                SimulationOption(
                    id = "panen_b",
                    label = "Panen Pagi Menjelang Siang (35 Hari)",
                    description = "Menunggu bobot lebih besar sedikit meski suhu lingkungan mulai hangat.",
                    costImpact = 250,
                    costScore = 74,
                    timeScore = 74,
                    qualityScore = 76,
                    riskScore = 72,
                    consequenceNote = "Konsumsi pakan 3 hari terakhir sedikit menaikkan FCR."
                ),
                SimulationOption(
                    id = "panen_c",
                    label = "Panen Terlambat di Siang Terik (42 Hari)",
                    description = "Menunggu spekulasi kenaikan harga sambil memanen di bawah terik matahari.",
                    costImpact = 950,
                    costScore = 45,
                    timeScore = 45,
                    qualityScore = 52,
                    riskScore = 38,
                    consequenceNote = "Ayam stres panas, risiko mati saat muat tinggi, dan biaya pakan membengkak."
                )
            )
        ),
        SimulationStep(
            index = 5,
            stageTitle = "6. Penanganan Produk",
            prompt = "Bagaimana penanganan ayam panen menuju tahap pemotongan dan pembersihan karkas?",
            options = listOf(
                SimulationOption(
                    id = "produk_a",
                    label = "Keranjang Berventilasi + RPH/RPA Bersertifikat Halal & NKV",
                    description = "Kepadatan keranjang diatur dan pemotongan higienis berpendingin cepat.",
                    costImpact = -150,
                    costScore = 84,
                    timeScore = 88,
                    qualityScore = 96,
                    riskScore = 94,
                    consequenceNote = "Karkas bersih, segar, bebas kontaminasi silang, dan memenuhi standar ASUH."
                ),
                SimulationOption(
                    id = "produk_b",
                    label = "Pemotongan di Tempat Penampungan Tradisional Bersih",
                    description = "Biaya jasa lebih murah, namun fasilitas pendingin pascapotong terbatas.",
                    costImpact = 100,
                    costScore = 78,
                    timeScore = 76,
                    qualityScore = 70,
                    riskScore = 62,
                    consequenceNote = "Harus segera terjual di hari yang sama karena daya simpan pendek."
                ),
                SimulationOption(
                    id = "produk_c",
                    label = "Tumpuk Keranjang Penuh & Cuci Karkas Air Seadanya",
                    description = "Memangkas ongkos muat dan air bersih tanpa sanitasi memadai.",
                    costImpact = 600,
                    costScore = 52,
                    timeScore = 60,
                    qualityScore = 40,
                    riskScore = 30,
                    consequenceNote = "Karkas banyak memar, cepat berbau, dan berisiko ditolak pembeli."
                )
            )
        ),
        SimulationStep(
            index = 6,
            stageTitle = "7. Pengolahan & Pengemasan",
            prompt = "Bagaimana bentuk produk akhir yang akan kamu tawarkan ke pasar?",
            options = listOf(
                SimulationOption(
                    id = "olah_a",
                    label = "Parting Karkas, Kemasan Vakum Label Halal & Beku (-18°C)",
                    description = "Memberi nilai tambah dengan potongan dada/paha higienis tahan simpan lama.",
                    costImpact = -200,
                    costScore = 82,
                    timeScore = 82,
                    qualityScore = 96,
                    riskScore = 92,
                    consequenceNote = "Nilai jual per kg naik dan siap masuk pasar modern maupun katering."
                ),
                SimulationOption(
                    id = "olah_b",
                    label = "Karkas Utuh Segar dalam Kemasan Food-Grade Sederhana",
                    description = "Proses cepat dengan biaya kemasan ringan untuk pasar harian.",
                    costImpact = 0,
                    costScore = 86,
                    timeScore = 90,
                    qualityScore = 80,
                    riskScore = 78,
                    consequenceNote = "Perputaran uang cepat jika langsung terserap oleh pedagang pasar pagi."
                ),
                SimulationOption(
                    id = "olah_c",
                    label = "Dijual Terbuka Tanpa Kemasan Maupun Sortir Ukuran",
                    description = "Menghemat biaya plastik dan tenaga sortir sepenuhnya.",
                    costImpact = 300,
                    costScore = 65,
                    timeScore = 70,
                    qualityScore = 48,
                    riskScore = 45,
                    consequenceNote = "Rentan debu/lalat dan hanya bisa bersaing di segmen harga termurah."
                )
            )
        ),
        SimulationStep(
            index = 7,
            stageTitle = "8. Distribusi",
            prompt = "Pilih moda distribusi untuk mengirimkan hasil peternakan ke pembeli.",
            options = listOf(
                SimulationOption(
                    id = "dist_a",
                    label = "Kendaraan Berpendingin (Cold Chain) Rute Terjadwal",
                    description = "Menjaga suhu 0–4°C (atau -18°C beku) dengan rute pengiriman efisien.",
                    costImpact = -150,
                    costScore = 84,
                    timeScore = 92,
                    qualityScore = 96,
                    riskScore = 94,
                    consequenceNote = "Produk tiba segar tanpa susut mutu, kepercayaan pembeli meningkat."
                ),
                SimulationOption(
                    id = "dist_b",
                    label = "Boks Pendingin Portabel (Coolbox + Es) Jarak Dekat",
                    description = "Solusi ekonomis untuk pengiriman dalam kabupaten dengan waktu tempuh < 2 jam.",
                    costImpact = -100,
                    costScore = 88,
                    timeScore = 86,
                    qualityScore = 84,
                    riskScore = 82,
                    consequenceNote = "Sangat hemat biaya investasi untuk skala UMKM dan pasar lokal."
                ),
                SimulationOption(
                    id = "dist_c",
                    label = "Angkutan Terbuka Tanpa Es Maupun Pendingin",
                    description = "Ongkos kirim sangat murah, tanpa pelindung suhu selama perjalanan.",
                    costImpact = 500,
                    costScore = 54,
                    timeScore = 60,
                    qualityScore = 42,
                    riskScore = 32,
                    consequenceNote = "Produk cepat rusak dan berisiko retur akibat perubahan suhu."
                )
            )
        ),
        SimulationStep(
            index = 8,
            stageTitle = "9. Target Pasar",
            prompt = "Siapa target pasar utama yang kamu pilih untuk menyerap hasil panen?",
            options = listOf(
                SimulationOption(
                    id = "pasar_a",
                    label = "Kontrak Katering / Restoran (HOREKA) & Toko Daging Lokal",
                    description = "Saluran pendek dengan kepastian harga, volume rutin, dan pembayaran jelas.",
                    costImpact = -200,
                    costScore = 90,
                    timeScore = 90,
                    qualityScore = 92,
                    riskScore = 90,
                    consequenceNote = "Margin stabil, tidak tergantung tengkulak berlapis."
                ),
                SimulationOption(
                    id = "pasar_b",
                    label = "Penjualan Langsung Komunitas & Media Sosial + Pasar Pagi",
                    description = "Kombinasi pre-order konsumen rumah tangga dan pasokan ke pedagang eceran.",
                    costImpact = -100,
                    costScore = 86,
                    timeScore = 82,
                    qualityScore = 86,
                    riskScore = 84,
                    consequenceNote = "Membangun merek lokal dan kedekatan dengan konsumen akhir."
                ),
                SimulationOption(
                    id = "pasar_c",
                    label = "Menjual ke Banyak Perantara Tanpa Kepastian Harga",
                    description = "Menunggu pengepul datang ke kandang setelah panen tanpa kontrak awal.",
                    costImpact = 700,
                    costScore = 50,
                    timeScore = 55,
                    qualityScore = 60,
                    riskScore = 38,
                    consequenceNote = "Posisi tawar lemah dan pembayaran sering tertunda."
                )
            )
        )
    )

    fun calculateSummary(selections: Map<Int, SimulationOption>): SimulationSummary {
        val chosen = selections.values.toList()
        if (chosen.isEmpty()) {
            return SimulationSummary(
                totalEfficiencyScore = 0,
                costControlAvg = 0,
                timeAvg = 0,
                qualityAvg = 0,
                safetyAvg = 0,
                estimatedCostPerKgLabel = "-",
                estimatedCycleDays = 35,
                tierLabel = "Belum Selesai",
                recommendations = emptyList()
            )
        }

        val costAvg = chosen.map { it.costScore }.average().toInt()
        val timeAvg = chosen.map { it.timeScore }.average().toInt()
        val qualityAvg = chosen.map { it.qualityScore }.average().toInt()
        val safetyAvg = chosen.map { it.riskScore }.average().toInt()
        val total = ((costAvg * 0.28) + (timeAvg * 0.20) + (qualityAvg * 0.27) + (safetyAvg * 0.25)).toInt()

        // Educative illustrative cost per kg (e.g., base Rp21.500 + net impact)
        val rawCostPerKg = (21500 + chosen.sumOf { it.costImpact }).coerceIn(18500, 29500)
        val formattedCost = "Rp ${"%,d".format(rawCostPerKg).replace(',', '.')} / kg (Simulasi)"

        val cycleDays = when {
            timeAvg >= 85 -> 32
            timeAvg >= 70 -> 35
            else -> 41
        }

        val tier = when {
            total >= 85 -> "Rantai Pasok Sangat Efisien"
            total >= 70 -> "Rantai Pasok Cukup Baik"
            else -> "Perlu Perbaikan Rantai Pasok"
        }

        val recs = mutableListOf<String>()
        if (costAvg < 75) {
            recs.add("Tekan biaya produksi dengan membeli pakan secara kolektif melalui koperasi dan menjaga stok penyangga agar FCR tidak melonjak.")
        }
        if (timeAvg < 75) {
            recs.add("Percepat alur hulu-hilir dengan penjadwalan pengiriman input dan panen tepat waktu pada suhu sejuk.")
        }
        if (qualityAvg < 75) {
            recs.add("Tingkatkan mutu produk dengan bibit bersertifikat, RPH/RPA berstandar ASUH-NKV, dan pengemasan berpendingin.")
        }
        if (safetyAvg < 75) {
            recs.add("Kurangi risiko gagal panen dan kerugian harga lewat biosekuriti 3 zona serta kontrak pasar langsung (HOREKA/ritel).")
        }
        if (recs.isEmpty()) {
            recs.add("Strategi rantai pasokmu sudah sangat seimbang dari hulu hingga hilir! Pertahankan pencatatan recording harian dan evaluasi margin tiap siklus.")
        }

        return SimulationSummary(
            totalEfficiencyScore = total,
            costControlAvg = costAvg,
            timeAvg = timeAvg,
            qualityAvg = qualityAvg,
            safetyAvg = safetyAvg,
            estimatedCostPerKgLabel = formattedCost,
            estimatedCycleDays = cycleDays,
            tierLabel = tier,
            recommendations = recs
        )
    }
}
