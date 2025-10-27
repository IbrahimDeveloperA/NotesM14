package com.ika.notesm14.ui.main

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ika.notesm14.App
import com.ika.notesm14.data.models.NotesModel
import com.ika.notesm14.databinding.FragmentMainBinding
import com.ika.notesm14.ui.main.adapter.NotesAdapter

class MainFragment : Fragment() {
    private lateinit var binding: FragmentMainBinding
    private val noteAdapter: NotesAdapter = NotesAdapter(::onLongClick, ::onClick)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        try {
            binding.tvName.text = "sdfsdf";
            Log.d("ololo", "onCreateView: Success")
        }catch (e: Exception){
            Log.e("oloo", "onCreateView: $e", )
        }
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        getData()
        setupListener()
    }

    private fun onLongClick(notesModel: NotesModel) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setMessage("Удалить notes?")
            .setPositiveButton("Да") { dialog, id ->
                App.db.dao().deleteNote(notesModel)
                getData()
            }
            .setNegativeButton("Нет") { dialog, id ->

            }
        builder.create()
        builder.show()
    }

    private fun onClick(notesModel: NotesModel) {
        val action = MainFragmentDirections.actionMainFragmentToCreateNotesFragment(notesModel)
        findNavController().navigate(action)
    }

    private fun setupListener() {
        binding.btnCreate.setOnClickListener {
            val action = MainFragmentDirections.actionMainFragmentToCreateNotesFragment(null)
            findNavController().navigate(action)
        }
    }



    private fun getData() {
        val notesList = App.db.dao().getNotes()
        noteAdapter.addNotes(notesList)
    }

    private fun initView() {
//        binding.rvNotes.adapter = noteAdapter
//        parseNumber("1sdsdf")
    }

    fun parseNumber(input: String) {
        try {
            val number = input.toInt()
            Log.d("ololo", "(\"✅ Успешно! Вы ввели число: $number\") ", )
        } catch (e: NumberFormatException) {
            Log.e("ololo", "❌ Ошибка: \"$input\" не является числом. ", )
            println("")
        } catch (e: Exception) {
            Log.e("ololo", "parseNumber: ${e.message}", )
        }
    }

}