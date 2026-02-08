package com.example.andromeda

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.andromeda.databinding.ActivityMainBinding
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!
    private val viewModel : MyViewModel by viewModels{
        MyViewModelFactory(
            repository = Repository(
                api = FakeApi(
                    api = Data()
                )
            )
        )
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val adapter = Adapter()
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adapter
        }

        lifecycleScope.launch {
            viewModel.state.collect { state ->
                when(state){
                    is UserListState.Data -> {
                        adapter.submitList(state.users)
                    }
                    is UserListState.Error -> {
                        binding.statusLoad.text = state.message
                        binding.buttonRetry.visibility = View.VISIBLE
                    }
                    UserListState.Loading -> {
                        binding.statusLoad.text = "Loading..."
                    }
                }
            }
        }

        binding.buttonRetry.setOnClickListener {
            viewModel.retry()
        }

        viewModel.load()
    }



    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}