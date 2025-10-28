      ******************************************************************
      * COPYBOOK EIPD03P3
      * SIZE -   571 - 12136346
      *
      * CREATED:        08/01/11
      * SERVICE:        PRD3X4 ICC PRODUCER GROUP RETRIEVAL
      * OPERATION:      GetProducerGroupWithMembershipList3X4
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 PD03P3-MSG-REPLY.
        02 PD03P3-GET-PROD-GRP-MEMBR-LIST.
           05 PD03P3-ERR-DATA.
              10 PD03P3-ERR-CODE                         PIC X(10).
              10 PD03P3-ERR-SVRTY-LVL-CODE               PIC X(01).
              10 PD03P3-ERR-DESC                         PIC X(255).
              10 PD03P3-ERR-FILLER1                      PIC X(75).
              10 PD03P3-ERR-SRC-ID                       PIC X(50).
              10 PD03P3-ERR-FILLER2                      PIC X(75).
           05 PD03P3-REPLY-DATA.
              10 PD03P3-PROD-GRP-MEMBER-CNT                 PIC 9(04).
              10 PD03P3-MORE-DATA-AVAIL-IND                 PIC X(01).
              10 PD03P3-PROD-GRP-MEMBER OCCURS 25 TIMES
                 DEPENDING ON PD03P3-PROD-GRP-MEMBER-CNT
                 INDEXED BY X-PD03P3-PROD-GRP-MEMBER.
                 15 PD03P3-PROD-GRP-SET.
                    20 PD03P3-PROD-GRP-NAME                PIC X(35).
                    20 PD03P3-ORGANIZ-TYP-ABBR             PIC X(10).
                    20 PD03P3-ORGANIZ-CODE                 PIC X(10).
                 15 PD03P3-PROD-GRP-ID                     PIC X(18).
                 15 PD03P3-PROD-GRP-TAG-DESC               PIC X(254).
                 15 PD03P3-PROD-GRP-MEMBER-INFO-CT         PIC 9(04).
                 15 PD03P3-PROD-GRP-MEMBER-INFO OCCURS 2500 TIMES
                    INDEXED BY X-PD03P3-PROD-GRP-MEMBER-INFO.
                    20 PD03P3-PROD-NAME                      PIC X(80).
                    20 PD03P3-PROD-NO                        PIC X(07).
                    20 PD03P3-PROD-SUB-NO                    PIC X(05).
                    20 PD03P3-PROD-BR-NO                     PIC X(04).
                    20 PD03P3-ZONE-NO                        PIC X(03).
                    20 PD03P3-PROD-APPT-STATUS-CODE          PIC X(01).
                    20 PD03P3-COMBINE-PROD-GRP-CODE          PIC X(04).
                    20 PD03P3-PROD-GRP-MEMBER-EFF-DT         PIC X(10).
                    20 PD03P3-PROD-GRP-MEMBER-EXP-DT         PIC X(10).
                    20 PD03P3-ROW-EFF-DATE                   PIC X(10).
                    20 PD03P3-ROW-EXP-DATE                   PIC X(10).
                    20 PD03P3-PROD-AGRMNT-ROLE-CODE          PIC X(05).
                    20 PD03P3-COML-AGRMNT-NO                 PIC 9(09).
                    20 PD03P3-PERS-AGRMNT-NO                 PIC 9(09).
                    20 PD03P3-PROD-GRP-INFO-FILLER           PIC X(27).
                 15 PD03P3-PROD-GRP-MEMBER-FILLER            PIC X(100).
              10 PD03P3-PROD-GRP-FILLER                      PIC X(100).
