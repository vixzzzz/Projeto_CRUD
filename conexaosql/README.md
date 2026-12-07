# ConexaoSQL portátil para Windows

O aplicativo usa SQLite. O arquivo `dbhouse.sqlite` e as tabelas são criados
automaticamente na primeira conexão ao banco; não é necessário instalar ou
configurar um servidor de banco de dados.

## Gerar o pacote portátil

Em um Windows 10 ou superior x64, instale o JDK 21 e o Maven, abra o PowerShell
nesta pasta e execute:

```powershell
.\build-portable-windows.ps1
```

Se o PowerShell bloquear a execução do script, execute-o para esta sessão:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\build-portable-windows.ps1
```

O pacote será gerado em uma pasta com data e hora dentro de `dist`; use o
caminho impresso pelo script. Para usar em outro PC, copie a pasta inteira
para o pendrive e execute `conexaosql.exe`. O pacote inclui o runtime Java,
então os PCs de destino não precisam ter Java ou Maven instalados.

O banco fica em `dbhouse.sqlite`, ao lado do executável, e os dados
permanecem no pendrive. Faça cópias de segurança desse arquivo e feche o
aplicativo antes de remover o pendrive. A pasta precisa permitir gravação.
Ao gerar uma nova versão, copie o `dbhouse.sqlite` da versão anterior para a
nova pasta com o aplicativo fechado, se quiser manter os mesmos dados.

Este pacote é para Windows x64; outros sistemas operacionais e arquiteturas
precisam de um pacote próprio.
