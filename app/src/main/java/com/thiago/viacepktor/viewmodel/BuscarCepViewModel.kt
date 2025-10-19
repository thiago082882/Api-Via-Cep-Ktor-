package com.thiago.viacepktor.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thiago.viacepktor.repositorio.RepositorioViaCep
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BuscarCepViewModel @Inject constructor(
    private val repositorioViaCep: RepositorioViaCep
) : ViewModel() {

    fun  buscarCep(
        cep:String,
        resServidor : (String,String,String,String) -> Unit,
        mensagemErro:(String)->Unit
    ){
      viewModelScope.launch {
          repositorioViaCep.buscarCep(cep,resServidor,mensagemErro)

      }
    }

}