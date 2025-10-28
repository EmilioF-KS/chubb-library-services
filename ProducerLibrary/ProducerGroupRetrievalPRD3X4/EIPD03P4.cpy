      ******************************************************************
      * COPYBOOK EIPD03P4
      * SIZE -   570 - 1017370
      *
      * CREATED:        08/01/11
      * SERVICE:        PRD3X4 ICC PRODUCER group RETRIEVAL
      * OPERATION:      GetProducerIdentifierWithGroupList3X4
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 PD03P4-MSG-REPLY.
        02 PD03P4-GET-PROD-ID-GRP-LIST.
           05 PD03P4-ERR-DATA.
              10 PD03P4-ERR-CODE                         PIC X(10).
              10 PD03P4-ERR-SVRTY-LVL-CODE               PIC X(01).
              10 PD03P4-ERR-DESC                         PIC X(255).
              10 PD03P4-ERR-FILLER1                      PIC X(75).
              10 PD03P4-ERR-SRC-ID                       PIC X(50).
              10 PD03P4-ERR-FILLER2                      PIC X(75).
           05 PD03P4-REPLY-DATA.
              10 PD03P4-PROD-ID-GRP-CNT                     PIC 9(04).
              10 PD03P4-PROD-ID-GRP OCCURS 100 TIMES
                 DEPENDING ON PD03P4-PROD-ID-GRP-CNT
                 INDEXED BY X-PD03P4-PROD-ID-GRP-X.
                 15 PD03P4-PROD-NO                          PIC X(07).
                 15 PD03P4-PROD-SUB-NO                      PIC X(05).
                 15 PD03P4-PROD-TAG-DESC                    PIC X(254).
                 15 PD03P3-PROD-AGRMNT-ROLE-CODE            PIC X(05).
                 15 PD03P3-COML-AGRMNT-NO                   PIC 9(09).
                 15 PD03P3-PERS-AGRMNT-NO                   PIC 9(09).
                 15 PD03P4-PROD-FILLER                      PIC X(27).
                 15 PD03P4-PROD-GRP-CNT                     PIC 9(02).
                 15 PD03P4-PROD-GRP OCCURS 50 TIMES
                    INDEXED BY X-PD03P4-PROD-GRP.
                    20 PD03P4-PROD-GRP-NAME                 PIC X(35).
                    20 PD03P4-ORGANIZ-TYP-ABBR              PIC X(10).
                    20 PD03P4-ORGANIZ-CODE                  PIC X(10).
                    20 PD03P4-PROD-GRP-ID                   PIC X(18).
                    20 PD03P4-PROD-GRP-TYP-CODE             PIC X(03).
                    20 PD03P4-PROD-GRP-TYP-NAME             PIC X(25).
                    20 PD03P4-COMBINE-PROD-GRP-CODE         PIC X(04).
                    20 PD03P4-PROD-GRP-MEMBER-EFF-DT        PIC X(10).
                    20 PD03P4-PROD-GRP-MEMBER-EXP-DT        PIC X(10).
                    20 PD03P4-ROW-EFF-DATE                  PIC X(10).
                    20 PD03P4-ROW-EXP-DATE                  PIC X(10).
                    20 PD03P4-PROD-GRP-FILLER               PIC X(50).
                 15 PD03P4-PROD-ID-GRP-FILLER               PIC X(100).
              10 PD03P4-PROD-ID-FILLER                      PIC X(100).
