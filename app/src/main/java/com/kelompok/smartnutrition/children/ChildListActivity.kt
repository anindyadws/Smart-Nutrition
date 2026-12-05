package com.kelompok.smartnutrition.children

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R

data class ChildData(
    val name: String,
    val birthDate: String,
    val gender: String,
    val weight: String,
    val height: String
)

class ChildListActivity : AppCompatActivity() {

    private val children = mutableListOf<ChildData>()

    private lateinit var container: LinearLayout
    private lateinit var tvEmpty: TextView

    private val addChildLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == RESULT_OK) {
                val data = result.data ?: return@registerForActivityResult

                val child = ChildData(
                    data.getStringExtra("child_name") ?: "",
                    data.getStringExtra("birth_date") ?: "",
                    data.getStringExtra("gender") ?: "",
                    data.getStringExtra("weight") ?: "",
                    data.getStringExtra("height") ?: ""
                )

                children.add(child)
                showChildren()
            }
        }

    private val detailLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            val data = result.data ?: return@registerForActivityResult
            val position = data.getIntExtra("child_position", -1)

            if (position !in children.indices) return@registerForActivityResult

            if (result.resultCode == RESULT_OK) {
                children[position] = ChildData(
                    data.getStringExtra("child_name") ?: "",
                    data.getStringExtra("birth_date") ?: "",
                    data.getStringExtra("gender") ?: "",
                    data.getStringExtra("weight") ?: "",
                    data.getStringExtra("height") ?: ""
                )
                showChildren()
            } else if (result.resultCode == RESULT_FIRST_USER) {
                children.removeAt(position)
                showChildren()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_list)

        container = findViewById(R.id.childrenContainer)
        tvEmpty = findViewById(R.id.tvEmptyChildren)

        findViewById<Button>(R.id.btnAddChild).setOnClickListener {
            val intent = Intent(this, ChildFormActivity::class.java)
            addChildLauncher.launch(intent)
        }

        showChildren()
    }

    private fun showChildren() {
        container.removeAllViews()

        tvEmpty.visibility =
            if (children.isEmpty()) android.view.View.VISIBLE
            else android.view.View.GONE

        children.forEachIndexed { index, child ->

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(20, 18, 20, 18)
                setBackgroundColor(android.graphics.Color.rgb(220, 252, 231))
                isClickable = true
                isFocusable = true
                gravity = Gravity.CENTER_VERTICAL
            }

            val name = TextView(this).apply {
                text = child.name
                textSize = 18f
                setTextColor(android.graphics.Color.rgb(21, 128, 61))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val information = TextView(this).apply {
                text = "${child.gender} • ${child.birthDate}"
                textSize = 14f
                setTextColor(android.graphics.Color.rgb(71, 115, 84))
            }

            card.addView(name)
            card.addView(information)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }

            container.addView(card, params)

            card.setOnClickListener {
                val intent = Intent(this, ChildDetailActivity::class.java).apply {
                    putExtra("child_name", child.name)
                    putExtra("birth_date", child.birthDate)
                    putExtra("gender", child.gender)
                    putExtra("weight", child.weight)
                    putExtra("height", child.height)
                    putExtra("child_position", index)
                }

                detailLauncher.launch(intent)
            }
        }
    }
}