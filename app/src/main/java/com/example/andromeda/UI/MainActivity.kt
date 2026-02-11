package com.example.andromeda.UI

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.andromeda.Data.RetrofitClient
import com.example.andromeda.Data.RetrofitClient.userApi
import com.example.andromeda.Domain.UserRepository
import com.example.andromeda.Domain.UiState
import com.example.andromeda.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!
    private val viewModel : MyViewModel by viewModels {
        MyViewModelFactory(
            repository = UserRepository(
                api = userApi
            )
        )
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                left = systemBars.left,
                top = systemBars.top,
                right = systemBars.right,
                bottom = systemBars.bottom
            )
            insets
        }


        val adapter = Adapter(){ clickedName ->
            viewModel.clickCheckBox(clickedName)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adapter
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.state.collect { state ->
                    when(state){
                        is UiState.Data -> {
                            adapter.updateList(state.users)
                            binding.statusLoad.visibility = View.GONE
                            binding.buttonRetry.visibility = View.GONE
                        }
                        is UiState.Error -> {
                            binding.statusLoad.text = state.message
                            binding.buttonRetry.visibility = View.VISIBLE
                            binding.statusLoad.visibility = View.VISIBLE
                        }
                        is UiState.Loading -> {
                            binding.statusLoad.text = "Loading..."
                            binding.buttonRetry.visibility = View.GONE
                            binding.statusLoad.visibility = View.VISIBLE
                        }
                    }
                }
            }
        }


        binding.buttonRetry.setOnClickListener {
            viewModel.retry()
        }

    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}