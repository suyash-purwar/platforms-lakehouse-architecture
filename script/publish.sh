#!/usr/bin/env bash

docker compose exec spark-master /opt/spark/bin/spark-submit \
--master spark://spark-master:7077 \
--class lakehouse.architecture.Main \
--deploy-mode client \
--total-executor-cores 2 \
/opt/spark-apps/lakehouse-architecture.jar
