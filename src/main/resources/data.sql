-- Sample Bank Directory Data
-- German banks (bank code is 8 digits, positions 5-12 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('DE', '37040044', 'COBADEFFXXX', 'Commerzbank AG'),
    ('DE', '50010517', 'INGDDEFFXXX', 'ING-DiBa AG'),
    ('DE', '10010010', 'PBNKDEFFXXX', 'Postbank'),
    ('DE', '70010080', 'PBNKDEFFXXX', 'Postbank München'),
    ('DE', '50070010', 'DEUTDEFFXXX', 'Deutsche Bank'),
    ('DE', '10070000', 'DEUTDEBBXXX', 'Deutsche Bank Berlin'),
    ('DE', '50050000', 'HELODEF1XXX', 'Landesbank Hessen-Thüringen'),
    ('DE', '76010085', 'PBNKDEFF760', 'Postbank Nürnberg'),
    ('DE', '20050000', 'HABORDEF XXX', 'Hamburger Sparkasse')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Dutch banks (bank code is 4 characters, positions 5-8 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('NL', 'ABNA', 'ABNANL2AXXX', 'ABN AMRO Bank'),
    ('NL', 'INGB', 'INGBNL2AXXX', 'ING Bank'),
    ('NL', 'RABO', 'RABONL2UXXX', 'Rabobank'),
    ('NL', 'TRIO', 'TRIONL2UXXX', 'Triodos Bank'),
    ('NL', 'BUNQ', 'BUNQNL2AXXX', 'bunq')
ON CONFLICT (country, bank_code) DO NOTHING;

-- French banks (bank code is 5 digits, positions 5-9 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('FR', '30004', 'BNPAFRPPXXX', 'BNP Paribas'),
    ('FR', '30003', 'SOGEFRPPXXX', 'Société Générale'),
    ('FR', '10107', 'CCBPFRPPXXX', 'Banque Populaire'),
    ('FR', '20041', 'PSSTFRPPXXX', 'La Banque Postale')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Spanish banks (bank code is 4 digits, positions 5-8 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('ES', '0049', 'BSCHESMMXXX', 'Banco Santander'),
    ('ES', '2100', 'CABORRKAXXX', 'CaixaBank'),
    ('ES', '0182', 'BBVAESMMXXX', 'BBVA')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Italian banks (bank code is 5 digits, positions 6-10 of IBAN, after check char)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('IT', '03069', 'BCITITMMXXX', 'Intesa Sanpaolo'),
    ('IT', '02008', 'UNCRITMMXXX', 'UniCredit')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Belgian banks (bank code is 3 digits, positions 5-7 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('BE', '310', 'BABORBBEXXX', 'ING Belgium'),
    ('BE', '000', 'BPOTBEB1XXX', 'bpost bank'),
    ('BE', '001', 'GEBABEBB XXX', 'BNP Paribas Fortis')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Austrian banks (bank code is 5 digits, positions 5-9 of IBAN)
INSERT INTO bank_directory (country, bank_code, bic, bank_name)
VALUES
    ('AT', '20111', 'GIBAATWWXXX', 'Erste Bank'),
    ('AT', '12000', 'BKAUATWWXXX', 'UniCredit Bank Austria')
ON CONFLICT (country, bank_code) DO NOTHING;

-- Sample TIPS Directory Data
-- Banks that are reachable via TIPS network
INSERT INTO tips_directory (bic, participant_type, reachable, valid_from, valid_to, participant_name)
VALUES
    ('COBADEFFXXX', 'DIRECT', true, '2018-11-30', NULL, 'Commerzbank AG'),
    ('INGDDEFFXXX', 'DIRECT', true, '2018-11-30', NULL, 'ING-DiBa AG'),
    ('DEUTDEFFXXX', 'DIRECT', true, '2019-01-15', NULL, 'Deutsche Bank'),
    ('DEUTDEBBXXX', 'DIRECT', true, '2019-01-15', NULL, 'Deutsche Bank Berlin'),
    ('ABNANL2AXXX', 'DIRECT', true, '2019-03-01', NULL, 'ABN AMRO Bank'),
    ('INGBNL2AXXX', 'DIRECT', true, '2019-02-01', NULL, 'ING Bank Netherlands'),
    ('RABONL2UXXX', 'DIRECT', true, '2019-06-15', NULL, 'Rabobank'),
    ('BNPAFRPPXXX', 'DIRECT', true, '2019-04-01', NULL, 'BNP Paribas'),
    ('SOGEFRPPXXX', 'DIRECT', true, '2019-05-01', NULL, 'Société Générale'),
    ('BSCHESMMXXX', 'DIRECT', true, '2019-07-01', NULL, 'Banco Santander'),
    ('BCITITMMXXX', 'DIRECT', true, '2019-08-01', NULL, 'Intesa Sanpaolo'),
    ('UNCRITMMXXX', 'DIRECT', true, '2019-09-01', NULL, 'UniCredit'),
    ('GIBAATWWXXX', 'DIRECT', true, '2019-10-01', NULL, 'Erste Bank Austria'),
    ('BKAUATWWXXX', 'INDIRECT', true, '2020-01-15', NULL, 'UniCredit Bank Austria'),
    ('HELODEF1XXX', 'INDIRECT', true, '2020-03-01', NULL, 'Landesbank Hessen-Thüringen'),
    ('PBNKDEFFXXX', 'DIRECT', false, '2018-11-30', '2023-12-31', 'Postbank (discontinued)'),
    ('BUNQNL2AXXX', 'INDIRECT', true, '2021-01-01', NULL, 'bunq'),
    ('TRIONL2UXXX', 'DIRECT', true, '2020-06-01', NULL, 'Triodos Bank')
ON CONFLICT (bic) DO NOTHING;
