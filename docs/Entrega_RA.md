# EnergyAR

A missão é encontrar e coletar três componentes de energia em Ponta Grossa: sensor, filtro e bateria.

- **GPS e pontos.** A entrada no raio de 100 m de um ponto mostra o modelo local. Cada componente novo vale 10 pontos, até 30. Revisitar o ponto, encontrar o mesmo modelo em outro local ou apenas escolher um modelo na galeria não acrescenta pontos. Após sair do raio de 125 m, uma nova visita pode ser detectada.
- **Coleta.** O botão Coletar guarda um componente encontrado. Em um aparelho com ARCore e rastreamento ativo, posicione o modelo em uma superfície antes de coletar. Nos modos de prévia, a coleta é simulada.
- **Game Over.** Comece com três vidas. Cada toque em Coletar com um modelo que não pertence à missão tira uma vida. Aos zero, a cena, o GPS, a pontuação e o som pausam. Jogar novamente restaura as vidas e limpa a pontuação e os componentes registrados.
- **Endereço.** O geocodificador tenta exibir o endereço atual. Nos locais cadastrados, a descrição do ponto serve de referência se o serviço não estiver disponível.

## Coordenadas para o emulador

Use **Extended Controls → Location**. No painel, a ordem é latitude e longitude. Em `adb emu geo fix`, a ordem é longitude e latitude.

| Ponto | Latitude | Longitude | Modelo |
| --- | ---: | ---: | --- |
| Praça Marechal Floriano Peixoto | -25.097832 | -50.158968 | Sensor |
| Estação Saudade | -25.093350 | -50.153233 | Filtro |
| Parque Monteiro Lobato | -25.067722 | -50.149583 | Bateria |
| Buraco do Padre | -25.140285 | -50.051437 | Sensor |
| Parque Estadual de Vila Velha | -25.246317 | -50.021228 | Bateria |

## Roteiro de verificação

1. Abra a câmera, permita a localização precisa e envie as coordenadas da praça. Confira o endereço e os 10 pontos. Colete o sensor.
2. Envie o ponto da Estação Saudade e confira os 20 pontos. Envie as coordenadas do Buraco do Padre e confira que o sensor repetido mantém os 20 pontos.
3. Envie o Parque Monteiro Lobato e confira os 30 pontos. Para demonstrar a derrota, deixe pelo menos um componente sem coletar e abra um modelo de distração na galeria, por exemplo o sofá. Toque em Coletar três vezes.
4. Confira o Game Over e toque em Jogar novamente. Verifique as três vidas e a pontuação reiniciada.
5. Em um telefone com ARCore, repita o posicionamento em uma superfície real e confirme que a coleta depende do rastreamento. No emulador, confira os modelos em modo de prévia.
