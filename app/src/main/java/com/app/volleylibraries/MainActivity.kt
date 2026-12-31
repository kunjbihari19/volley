package com.app.volleylibraries

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
//lateinit var text: TextView
    lateinit var text1: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        load1()
        print("priti")

        }


          fun load1() {
              text1 = findViewById(R.id.name)

              val url = "https://dummyjson.com/users"

              val queue = Volley.newRequestQueue(this)

              val jsonob = JsonObjectRequest(
                  Request.Method.GET,
                  url,
                  null,
                  { response ->

                      val usersArray = response.getJSONArray("users")

                      val firstUser = usersArray.getJSONObject(0)

                      val name = firstUser.getString("firstName")
val lastn=firstUser.getString("lastName")
                      text1.text = name+""+lastn


                  },
                  { error ->
                      Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
                  }
              )

              queue.add(jsonob)
          }







    }