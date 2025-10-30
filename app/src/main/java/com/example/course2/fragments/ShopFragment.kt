package com.example.course2.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.course2.R
import com.example.course2.databinding.FragmentClothBinding
import com.example.course2.databinding.FragmentItemBinding
import com.example.course2.databinding.FragmentShopBinding


class ShopFragment : Fragment() {

    private var _binding : FragmentShopBinding? = null
    private val binding : FragmentShopBinding
        get()= _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentShopBinding.inflate(inflater)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val text = "Магазин \"Охота и рыбалка\" существует с 2005 года.\n" +
                "Мы занимается розничной и оптовой торговлей товарами для охоты и рыбалки.\n" +
                "Основной ассортимент: одежда, удочки, ножи.\n" +
                "\n" +
                "Адреса магазинов:\n" +
                "Красная, 2\n" +
                "Зеленая, 7\n" +
                "Синяя, 12\n" +
                "\n" +
                "Контакты:\n" +
                "+375-44-111-00-00\n" +
                "+375-25-222-11-00"
        binding.tvInfo.text = text
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        fun newInstance() = ShopFragment()
    }
}