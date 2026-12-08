package com.example.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CertificatePdfHelper {

    fun currentIndonesianDate(): String {
        val formatter = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))
        return formatter.format(Date())
    }

    fun printCertificatePdf(
        context: Context,
        participantName: String,
        completedSummary: String,
        completionDate: String
    ) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
        if (printManager == null) {
            Toast.makeText(context, "Layanan cetak tidak tersedia.", Toast.LENGTH_SHORT).show()
            return
        }

        val jobName = "Sertifikat_RANTAI_TERNAK"
        val adapter = object : PrintDocumentAdapter() {
            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback.onLayoutCancelled()
                    return
                }
                val info = PrintDocumentInfo.Builder("Sertifikat_Rantai_Ternak.pdf")
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(1)
                    .build()
                callback.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>,
                destination: ParcelFileDescriptor,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback
            ) {
                val pdfDoc = buildCertificatePdfDocument(
                    participantName = participantName,
                    completedSummary = completedSummary,
                    completionDate = completionDate
                )
                try {
                    FileOutputStream(destination.fileDescriptor).use { out ->
                        pdfDoc.writeTo(out)
                    }
                    callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                } catch (e: Exception) {
                    callback.onWriteFailed(e.message)
                } finally {
                    pdfDoc.close()
                }
            }
        }

        val attributes = PrintAttributes.Builder()
            .setMediaSize(PrintAttributes.MediaSize.ISO_A4.asLandscape())
            .build()

        printManager.print(jobName, adapter, attributes)
    }

    fun shareCertificatePdf(
        context: Context,
        participantName: String,
        completedSummary: String,
        completionDate: String
    ) {
        try {
            val certDir = File(context.cacheDir, "certificates").apply { mkdirs() }
            val safeFileName = "Sertifikat_Rantai_Ternak.pdf"
            val outFile = File(certDir, safeFileName)
            val pdfDoc = buildCertificatePdfDocument(
                participantName = participantName,
                completedSummary = completedSummary,
                completionDate = completionDate
            )
            FileOutputStream(outFile).use { out ->
                pdfDoc.writeTo(out)
            }
            pdfDoc.close()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Sertifikat Penyelesaian Pembelajaran — RANTAI TERNAK"
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "Simpan atau Bagikan Sertifikat PDF")
            )
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "Gagal membuat file PDF: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun buildCertificatePdfDocument(
        participantName: String,
        completedSummary: String,
        completionDate: String
    ): PdfDocument {
        val doc = PdfDocument()
        // A4 Landscape in points (72 dpi): 842 x 595
        val pageInfo = PdfDocument.PageInfo.Builder(842, 595, 1).create()
        val page = doc.startPage(pageInfo)
        drawCertificateCanvas(
            canvas = page.canvas,
            participantName = participantName.ifBlank { "Peserta Pembelajaran Terbuka" },
            completedSummary = completedSummary,
            completionDate = completionDate
        )
        doc.finishPage(page)
        return doc
    }

    private fun drawCertificateCanvas(
        canvas: Canvas,
        participantName: String,
        completedSummary: String,
        completionDate: String
    ) {
        val width = 842f
        val height = 595f

        // Background cream
        val bgPaint = Paint().apply { color = Color.parseColor("#FAF6EE") }
        canvas.drawRect(0f, 0f, width, height, bgPaint)

        // Outer Deep Forest Green border
        val outerBorder = Paint().apply {
            color = Color.parseColor("#1B4332")
            style = Paint.Style.STROKE
            strokeWidth = 14f
        }
        canvas.drawRect(22f, 22f, width - 22f, height - 22f, outerBorder)

        // Inner Gold border
        val innerBorder = Paint().apply {
            color = Color.parseColor("#D99B26")
            style = Paint.Style.STROKE
            strokeWidth = 3f
        }
        canvas.drawRect(36f, 36f, width - 36f, height - 36f, innerBorder)

        // Top Header Band
        val headerBand = Paint().apply { color = Color.parseColor("#1B4332") }
        canvas.drawRect(44f, 44f, width - 44f, 118f, headerBand)

        val centerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
        }

        // Header Text
        centerPaint.color = Color.parseColor("#F4B942")
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        centerPaint.textSize = 15f
        canvas.drawText("APLIKASI PEMBELAJARAN DIGITAL • SMK NEGERI 9 BONE", width / 2f, 72f, centerPaint)

        centerPaint.color = Color.WHITE
        centerPaint.textSize = 26f
        canvas.drawText("RANTAI TERNAK", width / 2f, 104f, centerPaint)

        // Certificate Title
        centerPaint.color = Color.parseColor("#1B4332")
        centerPaint.textSize = 32f
        canvas.drawText("SERTIFIKAT PENYELESAIAN PEMBELAJARAN", width / 2f, 174f, centerPaint)

        centerPaint.color = Color.parseColor("#4B5E52")
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        centerPaint.textSize = 15f
        canvas.drawText("Diberikan kepada:", width / 2f, 212f, centerPaint)

        // Participant Name
        centerPaint.color = Color.parseColor("#1B4332")
        centerPaint.typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        centerPaint.textSize = 34f
        canvas.drawText(participantName, width / 2f, 258f, centerPaint)

        // Underline below name
        val linePaint = Paint().apply {
            color = Color.parseColor("#D99B26")
            strokeWidth = 2.5f
        }
        canvas.drawLine(190f, 272f, width - 190f, 272f, linePaint)

        // Description
        centerPaint.color = Color.parseColor("#17221B")
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        centerPaint.textSize = 15f
        canvas.drawText(
            "Telah menyelesaikan pembelajaran mandiri mata pelajaran Dasar-Dasar Agribisnis Ternak",
            width / 2f,
            306f,
            centerPaint
        )
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        centerPaint.color = Color.parseColor("#2D6A4F")
        centerPaint.textSize = 16f
        canvas.drawText(
            "Kelas X Fase E SMK — Alur Rantai Pasok (Supply Chain) Agribisnis Ternak",
            width / 2f,
            332f,
            centerPaint
        )

        // Completed Summary Pill
        centerPaint.color = Color.parseColor("#4B5E52")
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        centerPaint.textSize = 14f
        canvas.drawText("Capaian: $completedSummary", width / 2f, 366f, centerPaint)

        // Footer Signature & Date
        val leftPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.LEFT
            color = Color.parseColor("#17221B")
        }
        val rightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.RIGHT
            color = Color.parseColor("#17221B")
        }

        leftPaint.textSize = 13f
        leftPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        canvas.drawText("Tanggal Penyelesaian:", 80f, 435f, leftPaint)
        leftPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        leftPaint.textSize = 15f
        canvas.drawText(completionDate, 80f, 458f, leftPaint)

        rightPaint.textSize = 13f
        rightPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        canvas.drawText("Guru Pengembang Pembelajaran,", width - 80f, 435f, rightPaint)
        rightPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        rightPaint.color = Color.parseColor("#1B4332")
        rightPaint.textSize = 16f
        canvas.drawText("RAHMA NINGSI, S.Pt.", width - 80f, 476f, rightPaint)
        rightPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        rightPaint.color = Color.parseColor("#4B5E52")
        rightPaint.textSize = 13f
        canvas.drawText("SMK NEGERI 9 BONE", width - 80f, 496f, rightPaint)

        // Disclaimer
        centerPaint.color = Color.parseColor("#6B7A70")
        centerPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.ITALIC)
        centerPaint.textSize = 11f
        canvas.drawText(
            "Catatan: Sertifikat ini merupakan bukti penyelesaian pembelajaran digital, bukan sertifikat kompetensi resmi.",
            width / 2f,
            544f,
            centerPaint
        )
    }
}
