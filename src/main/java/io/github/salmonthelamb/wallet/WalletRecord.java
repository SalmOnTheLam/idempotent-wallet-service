package io.github.salmonthelamb.wallet;

import java.util.UUID;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WalletRecord {

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestHeader("idempotent-key") UUID idempotentKey, 
            @RequestParam("debitorWalletId") long debitorWalletId, @RequestParam("creditorWalletId") long creditorWalletId,
            @RequestParam ("amount") double amount) {
        if (idempotentKey == null || debitorWalletId <= 0 || creditorWalletId <= 0 || amount <= 0) {
            return gResponseEntity("Transfer failed; invalid parameter(s) provided.", HttpStatusCode.valueOf(400));
        }

        return gResponseEntity("Transfer succeeded.", HttpStatusCode.valueOf(200));
    }

    private ResponseEntity<String> gResponseEntity(String body, HttpStatusCode httpStatusCode) {
        return new ResponseEntity<String>(body, httpStatusCode);
    }
}
