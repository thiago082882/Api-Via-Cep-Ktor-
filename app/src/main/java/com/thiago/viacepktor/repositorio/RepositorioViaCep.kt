package com.thiago.viacepktor.repositorio

import com.thiago.viacepktor.datasource.Servidor
import dagger.hilt.android.scopes.ViewModelScoped
import dagger.hilt.android.scopes.ViewScoped
import javax.inject.Inject


@ViewModelScoped
class RepositorioViaCep  @Inject constructor(
    private val servidor: Servidor
) {
    suspend fun  buscarCep(
        cep:String,
        resServidor : (String,String,String,String) -> Unit,
        mensagemErro:(String)->Unit
    ){
        servidor.buscarCep(cep,resServidor,mensagemErro)


    }
}