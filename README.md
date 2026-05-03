## SistemaNotas

Este projeto é um sistema em Java feito para organizar as notas de uma turma. Com ele, dá para cadastrar os alunos, lançar as notas de cada um e o programa já calcula a média sozinho, avisando quem passou, quem ficou de recuperação ou quem reprovou de vez.

Tecnologia utilizada (JAVA 21, IDE Eclipse)

Como executar no Eclipse

1. Clique em File e depois em Import.
2. Escolha Existing Projects into Workspace e selecione a pasta do projeto.
3. Com o projeto aberto, procure pelo arquivo TesteNotas.java no Package Explorer.
4. Clique com o botao direito nele e escolha Run As e depois Java Application.
5. O resultado vai aparecer na aba Console na parte de baixo do Eclipse.

# Descricao das classes

1. Classe Aluno Guarda o nome, a matrícula e as três notas do estudante. Ela faz as contas para ver a média e decide se o aluno está Aprovado, em Recuperação ou Reprovado, além de mostrar o boletim pronto.
2. Classe GerenciadorTurma É quem manda na turma de até 4 alunos. Ela salva os novos estudantes, mostra os boletins de todo mundo de uma vez, conta quantos passaram de ano e ainda fofoca quem foi o melhor aluno (a maior média) da sala.
3. Classe TesteNotas É a tela principal que o usuário vê. Ela cria um menu para você escolher o que quer fazer: cadastrar alguém, ver as notas ou dar aquela espiada em quem está aprovado.

João Gabriel Lopes Alvarenga / 2° Período