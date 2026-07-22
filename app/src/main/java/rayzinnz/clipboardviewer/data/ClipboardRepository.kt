package rayzinnz.clipboardviewer.data

import android.content.ClipboardManager
import android.content.Context
import android.content.ClipData

class ClipboardRepository(private val context: Context) {
    private val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    fun getPrimaryClip(): ClipData? {
        return clipboardManager.primaryClip
    }

    fun getMimeTypes(): List<String> {
        val description = clipboardManager.primaryClipDescription ?: return emptyList()
        val types = mutableListOf<String>()
        for (i in 0 until description.mimeTypeCount) {
            types.add(description.getMimeType(i))
        }
        return types
    }

    fun getContentForMimeType(mimeType: String): String? {
        val clip = clipboardManager.primaryClip ?: return null
        for (i in 0 until clip.itemCount) {
            val item = clip.getItemAt(i)
            // This is a simplified logic. In a real app, we might want to handle multiple items.
            // For now, we look at the first item that can provide the requested mime type.
            return when {
                mimeType == "text/plain" -> item.text?.toString()
                mimeType == "text/html" -> item.htmlText
                mimeType.startsWith("text/") -> item.text?.toString() ?: item.coerceToText(context).toString()
                else -> null
            }
        }
        return null
    }

    fun getInfoForMimeType(mimeType: String): String {
        val clip = clipboardManager.primaryClip ?: return "No clip data"
        val item = if (clip.itemCount > 0) clip.getItemAt(0) else null
        
        return buildString {
            append("MIME Type: $mimeType\n")
            if (item != null) {
                if (item.uri != null) append("URI: ${item.uri}\n")
                if (item.intent != null) append("Intent: ${item.intent}\n")
            }
            append("Item count: ${clip.itemCount}")
        }
    }
}
