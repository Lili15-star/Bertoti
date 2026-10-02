*Atividade 1:*
What precisely do we mean by software engineering? What distinguishes “software engineering” from “programming” or “computer science”? And why would Google have a unique perspective to add to the corpus of previous software engineering literature written over the past 50 years? The terms “programming” and “software engineering” have been used interchangeably for quite some time in our industry, although each term has a different emphasis and different implications. University students tend to study computer science and get jobs writing code as “programmers.” “Software engineering,” however, sounds more serious, as if it implies the application of some theoretical knowledge to build something real and precise. Mechanical engineers, civil engineers, aeronautical engineers, and those in other engineering disciplines all practice engineering. They all work in the real world and use the application of their theoretical knowledge to create something real. Software engineers also create “something real,” though it is less tangible than the things other engineers create. Unlike those more established engineering professions, current software engineering theory or practice is not nearly as rigorous. Aeronautical engineers must follow rigid guidelines and practices, because errors in their calculations can cause real damage; programming, on the whole, has traditionally not followed such rigorous practices. But, as software becomes more integrated into our lives, we must adopt and rely on more rigorous engineering methods. We hope this book helps others see a path toward more reliable software practices.

*Comentário:*
O Trecho começa a diferenciar engenharia de software de programação e ciência da computação e logo após explicita o real significado de Engenharia de Software que apenas de ter o objetivo de criar algo ela ainda sim é, menos tangível comparada com outras engenharias

-------------------------------------------------------
*Atividade 2:*
Programming Over Time We propose that “software engineering” encompasses not just the act of writing code, but all of the tools and processes an organization uses to build and maintain that code over time. What practices can a software organization introduce that will best keep its code valuable over the long term? How can engineers make a codebase more sustainable and the software engineering discipline itself more rigorous? We don’t have fundamental answers to these questions, but we hope that Google’s collective experience over the past two decades illuminates possible paths toward finding those answers. One key insight we share in this book is that software engineering can be thought of as “programming integrated over time.” What practices can we introduce to our code to make it sustainable—able to react to necessary change—over its life cycle, from conception to introduction to maintenance to deprecation? The book emphasizes three fundamental principles that we feel software organizations should keep in mind when designing, architecting, and writing their code:
 
Time and Change: How code will need to adapt over the length of its life
 
Scale and Growth: How an organization will need to adapt as it evolves
 
Trade-offs and Costs: How an organization makes decisions, based on the lessons of Time and Change and Scale and Growth

*Comentário:*
É possível dizer por meio do trecho que Engenharia de Software é muito além de código, pois se não tiver códigos bem estruturados e que estejam preparados para mudança ele não será algo produtivo e sustentável para o consumidor.

*Atividade 3:*
Citar e explicar 3 exemplos de tradeoffs em software
Banco de dados local X Cloud
 No local é possível mais controle, porém maior custo de infraestrutura e manutenção.
 Banco em Cloud mais flexibilidade e escalabilidade, porém dependência do provedor e custos recorrentes.
 Logo, o trade off é Controle × Flexibilidade/Praticidade pois o trade-off entre banco de dados local e banco em nuvem está principalmente entre controle e flexibilidade. No banco local, a empresa tem maior controle sobre sua infraestrutura, mas precisa assumir os custos e a complexidade de manutenção. Na nuvem, ela ganha flexibilidade e escalabilidade, mas passa a depender de um provedor externo. Portanto, a escolha depende do que é mais importante para o negócio.”

Testes Automatizados X Testes Manuais
O trade-off entre testes automatizados e testes manuais está principalmente entre velocidade a longo prazo/confiabilidade e baixo custo inicial/agilidade de lançamento. Nos testes automatizados, gasta-se um tempo considerável escrevendo código para testar a própria aplicação, o que atrasa a entrega inicial, mas garante que atualizações futuras não quebrem o sistema e acelera a validação a longo prazo. Nos testes manuais, o software é entregue muito mais rápido no começo e exige menos esforço imediato de código, mas exige testes repetitivos e suscetíveis a falhas humanas a cada nova versão lançada. Portanto, a escolha depende da maturidade e do ciclo de vida planejado para o produto.

Android X IOS
Ao desenvolver para Android, o software consegue atingir um número muito maior de usuários globais e oferece ampla liberdade para acessar funções do sistema operacional, mas a equipe precisa gastar muito mais tempo tratando a fragmentação de telas, versões e comportamentos de hardware diferentes. Ao desenvolver para iOS, a equipe trabalha com um ecossistema padronizado, menos dispositivos para testar e usuários com maior propensão de consumo na loja, mas precisa submeter o software a regras rígidas de aprovação da Apple e fica limitada às restrições do sistema. Portanto, a escolha depende do público-alvo e da estratégia de mercado do aplicativo.
