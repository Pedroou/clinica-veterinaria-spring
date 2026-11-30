-- Banco de dados da Clínica Veterinária Bicho Amigo (H2)
-- Apaga as tabelas, cria de novo e insere dados de exemplo.

DROP TABLE IF EXISTS consulta;
DROP TABLE IF EXISTS animal;
DROP TABLE IF EXISTS veterinario;
DROP TABLE IF EXISTS tutor;

CREATE TABLE tutor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(255) NOT NULL,
    telefone VARCHAR(255),
    email VARCHAR(255),
    endereco VARCHAR(255)
);

CREATE TABLE veterinario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    crmv VARCHAR(255) NOT NULL,
    especialidade VARCHAR(255),
    telefone VARCHAR(255)
);

CREATE TABLE animal (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    especie VARCHAR(255),
    raca VARCHAR(255),
    sexo VARCHAR(255),
    data_nascimento DATE,
    peso DOUBLE PRECISION,
    tutor_id BIGINT NOT NULL,
    FOREIGN KEY (tutor_id) REFERENCES tutor (id)
);

CREATE TABLE consulta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data DATE NOT NULL,
    hora TIME NOT NULL,
    animal_id BIGINT NOT NULL,
    veterinario_id BIGINT NOT NULL,
    motivo VARCHAR(255),
    diagnostico VARCHAR(255),
    valor DOUBLE PRECISION,
    situacao VARCHAR(255),
    FOREIGN KEY (animal_id) REFERENCES animal (id),
    FOREIGN KEY (veterinario_id) REFERENCES veterinario (id)
);

INSERT INTO tutor (nome, cpf, telefone, email, endereco) VALUES
('Maria Helena da Silva', '482.915.736-46', '(51) 99812-3456', 'mariahelena.silva@gmail.com', 'Rua Sete de Setembro, 512 - Centro, Osório/RS'),
('João Carlos Pereira', '713.604.289-50', '(51) 99634-7781', 'joaocarlos.pereira@hotmail.com', 'Avenida Getúlio Vargas, 1340 - Centro, Osório/RS'),
('Ana Paula Fernandes', '205.873.941-88', '(51) 98455-2093', 'anapaula.fernandes@gmail.com', 'Rua Machado de Assis, 87 - Glória, Osório/RS'),
('Carlos Eduardo Machado', '936.142.058-51', '(51) 99721-4508', 'cadu.machado@yahoo.com.br', 'Rua Barão do Rio Branco, 230 - Porto Lacustre, Osório/RS'),
('Fernanda Rodrigues Costa', '658.290.417-58', '(51) 98117-6325', 'fernanda.rcosta@gmail.com', 'Rua das Gaivotas, 45 - Atlântida Sul, Osório/RS');

INSERT INTO veterinario (nome, crmv, especialidade, telefone) VALUES
('Ricardo Alves Medeiros', 'CRMV-RS 08452', 'Clínica Geral', '(51) 99654-1122'),
('Juliana Souza Ramos', 'CRMV-RS 11237', 'Dermatologia', '(51) 99318-4470'),
('Felipe Martins Becker', 'CRMV-RS 13980', 'Cirurgia', '(51) 98276-9015');

INSERT INTO animal (nome, especie, raca, sexo, data_nascimento, peso, tutor_id) VALUES
('Thor', 'Cão', 'Labrador', 'Macho', '2019-03-14', 32.5, 1),
('Mel', 'Cão', 'Sem raça definida', 'Fêmea', '2021-07-02', 12.3, 1),
('Mia', 'Gato', 'Siamês', 'Fêmea', '2020-11-20', 4.2, 2),
('Bob', 'Cão', 'Poodle', 'Macho', '2016-05-09', 7.8, 3),
('Frajola', 'Gato', 'Sem raça definida', 'Macho', '2022-01-15', 5.1, 4),
('Pipoca', 'Outro', 'Coelho Mini Lop', 'Fêmea', '2023-04-10', 1.6, 5),
('Luna', 'Cão', 'Golden Retriever', 'Fêmea', '2018-08-25', 28.0, 5);

INSERT INTO consulta (data, hora, animal_id, veterinario_id, motivo, diagnostico, valor, situacao) VALUES
('2026-11-03', '09:00:00', 1, 1, 'Vacinação anual', 'Animal saudável. Aplicadas a V10 e a antirrábica.', 180.00, 'Realizada'),
('2026-11-05', '14:30:00', 3, 2, 'Queda de pelo e coceira', 'Dermatite alérgica. Receitado shampoo e antialérgico por 10 dias.', 150.00, 'Realizada'),
('2026-11-10', '10:00:00', 4, 1, 'Check-up do animal idoso', 'Leve sobrepeso. Recomendada ração light.', 120.00, 'Realizada'),
('2026-11-18', '16:00:00', 5, 3, 'Castração', 'Procedimento sem intercorrências. Retirar os pontos em 10 dias.', 450.00, 'Realizada'),
('2026-11-24', '11:00:00', 7, 2, 'Retorno dermatológico', NULL, 100.00, 'Cancelada'),
('2026-11-27', '09:30:00', 2, 1, 'Consulta de rotina', NULL, 120.00, 'Agendada'),
('2026-12-02', '15:00:00', 6, 3, 'Avaliação dos dentes', NULL, 130.00, 'Agendada'),
('2026-12-04', '08:30:00', 1, 3, 'Mancando da pata traseira', NULL, 150.00, 'Agendada');
