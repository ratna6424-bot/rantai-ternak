package com.example.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import java.net.URLEncoder

object ShareHelper {

    const val DEFAULT_SHARE_MESSAGE =
        "Yuk, belajar bersama RANTAI TERNAK! Aplikasi pembelajaran interaktif Dasar-Dasar Agribisnis Ternak untuk semua orang. Mari memahami rantai pasok peternakan dari hulu hingga hilir."

    fun buildShareBody(publicUrl: String): String {
        val cleanUrl = publicUrl.trim()
        return if (cleanUrl.isNotBlank()) {
            "$DEFAULT_SHARE_MESSAGE\n\nAkses tautan aplikasi: $cleanUrl"
        } else {
            DEFAULT_SHARE_MESSAGE
        }
    }

    fun shareSystem(context: Context, publicUrl: String) {
        val text = buildShareBody(publicUrl)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "RANTAI TERNAK — Media Pembelajaran Agribisnis Ternak")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Bagikan RANTAI TERNAK"))
    }

    fun shareToWhatsApp(context: Context, publicUrl: String) {
        val text = buildShareBody(publicUrl)
        val encoded = URLEncoder.encode(text, "UTF-8")
        val waIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/?text=$encoded"))
        try {
            context.startActivity(waIntent)
        } catch (_: Exception) {
            shareSystem(context, publicUrl)
        }
    }

    fun shareToTelegram(context: Context, publicUrl: String) {
        val text = URLEncoder.encode(DEFAULT_SHARE_MESSAGE, "UTF-8")
        val urlParam = URLEncoder.encode(publicUrl.trim().ifBlank { "https://t.me" }, "UTF-8")
        val tgIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://t.me/share/url?url=$urlParam&text=$text")
        )
        try {
            context.startActivity(tgIntent)
        } catch (_: Exception) {
            shareSystem(context, publicUrl)
        }
    }

    fun shareToFacebook(context: Context, publicUrl: String) {
        val cleanUrl = publicUrl.trim()
        if (cleanUrl.isNotBlank()) {
            val encodedUrl = URLEncoder.encode(cleanUrl, "UTF-8")
            val encodedQuote = URLEncoder.encode(DEFAULT_SHARE_MESSAGE, "UTF-8")
            val fbIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.facebook.com/sharer/sharer.php?u=$encodedUrl&quote=$encodedQuote")
            )
            try {
                context.startActivity(fbIntent)
                return
            } catch (_: Exception) {
                // fallback to system share
            }
        }
        shareSystem(context, publicUrl)
    }

    fun copyToClipboard(context: Context, publicUrl: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val text = buildShareBody(publicUrl)
        clipboard.setPrimaryClip(ClipData.newPlainText("RANTAI TERNAK", text))
        val msg = if (publicUrl.isNotBlank()) {
            "Tautan & pesan undangan berhasil disalin!"
        } else {
            "Pesan undangan belajar berhasil disalin!"
        }
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }

    fun openExternalUrl(context: Context, url: String) {
        val normalized = if (url.startsWith("http://") || url.startsWith("https://")) {
            url
        } else {
            "https://$url"
        }
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(normalized))
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "Tidak dapat membuka tautan video.", Toast.LENGTH_SHORT).show()
        }
    }
}
