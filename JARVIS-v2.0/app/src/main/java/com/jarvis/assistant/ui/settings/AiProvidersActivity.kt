package com.jarvis.assistant.ui.settings

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jarvis.assistant.ai.AiProvider
import com.jarvis.assistant.ai.AiProviders
import com.jarvis.assistant.ai.AiRouter
import com.jarvis.assistant.ai.ProviderKeyStore
import kotlinx.coroutines.launch

/** 11 AI providers: key, model, on/off, test, models list, primary. Programmatic UI (XML nahi). */
class AiProvidersActivity : AppCompatActivity() {

    private lateinit var store: ProviderKeyStore
    private val keyFields = HashMap<String, EditText>()
    private val modelFields = HashMap<String, EditText>()
    private val statusViews = HashMap<String, TextView>()

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = ProviderKeyStore(this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(32))
        }
        root.addView(TextView(this).apply {
            text = "AI Providers"
            textSize = 22f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        })
        root.addView(TextView(this).apply {
            text = "Jitni keys daloge utne providers failover me kaam karenge. " +
                "Primary pehle try hota hai, fail hone par agla."
            textSize = 13f
            setPadding(0, dp(4), 0, dp(12))
        })

        // Primary spinner
        val names = listOf("Auto (list order)") + AiProviders.all.map { it.name }
        val spinner = Spinner(this)
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, names)
        val cur = AiProviders.all.indexOfFirst { it.id == store.primaryId }
        spinner.setSelection(if (cur >= 0) cur + 1 else 0)
        root.addView(TextView(this).apply { text = "Primary provider"; textSize = 13f })
        root.addView(spinner)

        AiProviders.all.forEach { root.addView(buildCard(it)) }

        root.addView(Button(this).apply {
            text = "Save all"
            setOnClickListener {
                saveAll()
                val idx = spinner.selectedItemPosition
                store.primaryId = if (idx <= 0) "" else AiProviders.all[idx - 1].id
                Toast.makeText(this@AiProvidersActivity, "Saved", Toast.LENGTH_SHORT).show()
                finish()
            }
        })

        setContentView(ScrollView(this).apply {
            addView(root, ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        })
    }

    private fun buildCard(p: AiProvider): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = dp(12) }
            setBackgroundResource(com.jarvis.assistant.R.drawable.bg_jarvis_row_item)
        }

        val header = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        header.addView(TextView(this).apply {
            text = p.name + if (p.isFree) "  • FREE" else "  • PAID"
            textSize = 16f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        val sw = Switch(this).apply { isChecked = store.isEnabled(p.id) }
        sw.setOnCheckedChangeListener { _, on -> store.setEnabled(p.id, on) }
        header.addView(sw)
        card.addView(header)

        card.addView(TextView(this).apply { text = p.note; textSize = 12f })

        val key = EditText(this).apply {
            hint = "API key"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            setSingleLine()
            setText(store.getKey(p.id))
        }
        keyFields[p.id] = key
        card.addView(key)

        val model = EditText(this).apply {
            hint = "Model"
            setSingleLine()
            setText(store.getModel(p.id))
        }
        modelFields[p.id] = model
        card.addView(model)

        val status = TextView(this).apply { textSize = 12f }
        statusViews[p.id] = status

        val buttons = LinearLayout(this)
        fun btn(label: String, onClick: () -> Unit) = Button(this).apply {
            text = label; textSize = 12f; setOnClickListener { onClick() }
        }.also { buttons.addView(it, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)) }

        btn("Get key") {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(p.keyUrl)))
        }
        btn("Models") {
            saveOne(p.id)
            status.text = "Models la raha hu..."
            lifecycleScope.launch {
                AiRouter.fetchModels(this@AiProvidersActivity, p.id).fold(
                    onSuccess = { list ->
                        status.text = "${list.size} models mile"
                        if (list.isNotEmpty()) {
                            AlertDialog.Builder(this@AiProvidersActivity)
                                .setTitle(p.name)
                                .setItems(list.take(300).toTypedArray()) { _, i ->
                                    model.setText(list[i])
                                }.show()
                        }
                    },
                    onFailure = { status.text = "Models fail: ${it.message}" }
                )
            }
        }
        btn("Test") {
            saveOne(p.id)
            status.text = "Test chal raha hai..."
            lifecycleScope.launch {
                AiRouter.test(this@AiProvidersActivity, p.id).fold(
                    onSuccess = { status.text = "OK: ${it.text.take(40)} (${it.model})" },
                    onFailure = { status.text = "Fail: ${it.message}" }
                )
            }
        }
        card.addView(buttons)
        card.addView(status)
        return card
    }

    private fun saveOne(id: String) {
        keyFields[id]?.let { store.setKey(id, it.text.toString()) }
        modelFields[id]?.let { store.setModel(id, it.text.toString()) }
    }

    private fun saveAll() = AiProviders.all.forEach { saveOne(it.id) }
}
