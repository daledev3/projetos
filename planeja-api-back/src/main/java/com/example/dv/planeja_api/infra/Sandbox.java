package com.example.dv.planeja_api.infra;

import com.example.dv.planeja_api.dominio.cartao.CartaoRepository;
import com.example.dv.planeja_api.dominio.cartao.model.BandeiraCartao;
import com.example.dv.planeja_api.dominio.cartao.model.CartaoEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Sandbox implements CommandLineRunner {

    @Autowired
    CartaoRepository cartaoRepository;

    public void salvarCartao() {
        CartaoEntity cartao = new CartaoEntity();
        cartao.setNome("ITAU PERSONALITE");
        cartao.setBandeiraCartao(BandeiraCartao.VISA);

        cartaoRepository.save(cartao);

    }

    @Override
    public void run(String... args) throws Exception {
        //salvarCartao();
    }
}
