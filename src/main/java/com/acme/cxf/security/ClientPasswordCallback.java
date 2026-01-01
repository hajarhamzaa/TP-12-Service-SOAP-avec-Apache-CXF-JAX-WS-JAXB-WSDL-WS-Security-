package com.acme.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;
import javax.security.auth.callback.*;
import java.io.IOException;

public class ClientPasswordCallback implements CallbackHandler {
  @Override
  public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
    for (Callback cb : callbacks) {
      if (cb instanceof WSPasswordCallback pc) {
        // Pour le test, nous utilisons le mot de passe "secret123"
        pc.setPassword("secret123");
      }
    }
  }
}
